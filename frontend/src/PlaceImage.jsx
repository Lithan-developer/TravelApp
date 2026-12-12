import { useEffect, useState } from 'react';

// Destination name -> Wikipedia article whose photo represents it.
// Names not listed here use the destination name itself.
const TITLES = {
  'Singapore': 'Marina Bay Sands', 'London': 'Tower Bridge', 'Monaco': 'Monte Carlo',
  'Maldives': 'Baa Atoll', 'Seychelles': "Anse Source d'Argent", 'Mauritius': 'Le Morne Brabant',
  'Fiji': 'Mamanuca Islands', 'Lakshadweep': 'Agatti Island', 'Kashmir': 'Dal Lake',
  'Varkala': 'Janardanaswamy Temple', 'Varkala Beach': 'Varkala', 'Puri Beach': 'Puri',
  'Hampi Heritage Zone': 'Virupaksha Temple, Hampi', 'Kyoto Luxury District': 'Gion',
  'Angkor Archaeological Park': 'Angkor Wat', 'Periyar Tiger Reserve': 'Periyar National Park',
  'Amritsar': 'Golden Temple', 'Madurai': 'Meenakshi Temple',
  'Tirupati': 'Venkateswara Temple, Tirumala', 'Mount Koya': 'Mount Kōya',
  'Bath': 'Bath, Somerset', 'Moab': 'Moab, Utah', 'Aspen': 'Aspen, Colorado',
  'Banff': 'Banff, Alberta', 'Gold Coast': 'Gold Coast, Queensland',
  'Fez': 'Fez, Morocco', 'Oaxaca': 'Oaxaca City'
};

const cache = new Map();
let active = 0;
const queue = [];

// Run at most 4 lookups at a time so Wikipedia does not throttle the page.
function next() {
  if (active >= 4 || !queue.length) return;
  active++;
  queue.shift()().finally(() => { active--; next(); });
}

function lookup(name) {
  if (cache.has(name)) return cache.get(name);
  const promise = new Promise(resolve => {
    queue.push(async () => {
      try {
        const key = 'place-img:' + name;
        const saved = localStorage.getItem(key);
        if (saved) return resolve(saved);
        const title = encodeURIComponent((TITLES[name] || name).replace(/ /g, '_'));
        const res = await fetch('https://en.wikipedia.org/api/rest_v1/page/summary/' + title);
        if (!res.ok) throw new Error(res.status);
        const url = (await res.json()).thumbnail?.source;
        if (!url || url.includes('.svg')) return resolve('');   // skip flags and maps
        localStorage.setItem(key, url);
        resolve(url);
      } catch {
        cache.delete(name);   // try again next time
        resolve('');
      }
    });
    next();
  });
  cache.set(name, promise);
  return promise;
}

export default function PlaceImage({ name, src, className }) {
  const custom = src && !/loremflickr|unsplash/.test(src) ? src : '';
  const [url, setUrl] = useState(custom);
  const [failed, setFailed] = useState(false);

  useEffect(() => {
    let alive = true;
    setFailed(false);
    setUrl(custom);
    if (!custom && name) lookup(name).then(u => alive && setUrl(u));
    return () => { alive = false; };
  }, [name, custom]);

  if (url && !failed) {
    return <img className={className} src={url} alt={name} loading="lazy" onError={() => setFailed(true)} />;
  }

  // Placeholder with its own colour per place while loading or if no photo exists.
  const hue = [...(name || '')].reduce((h, c) => (h * 31 + c.charCodeAt(0)) % 360, 7);
  return (
    <img className={className} alt={name}
      src={'data:image/svg+xml,' + encodeURIComponent(
        `<svg xmlns="http://www.w3.org/2000/svg" width="1200" height="800"><rect width="100%" height="100%" fill="hsl(${hue},35%,35%)"/><text x="50%" y="50%" fill="white" font-size="64" text-anchor="middle" font-family="sans-serif">${(name || '').replace(/&/g, '&amp;')}</text></svg>`)} />
  );
}
