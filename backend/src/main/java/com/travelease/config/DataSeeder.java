package com.travelease.config;

import com.travelease.model.*;
import com.travelease.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Configuration
public class DataSeeder {

    private static final String[][] CATEGORY_DATA = {
        // Family: ten destinations used only by this package category
        {"Family", "Ooty", "India"},
        {"Family", "Mysuru", "India"},
        {"Family", "Singapore", "Singapore"},
        {"Family", "Kuala Lumpur", "Malaysia"},
        {"Family", "Dubai", "UAE"},
        {"Family", "London", "United Kingdom"},
        {"Family", "Tokyo", "Japan"},
        {"Family", "Melbourne", "Australia"},
        {"Family", "Cape Town", "South Africa"},
        {"Family", "Prague", "Czech Republic"},
        // Friends: ten destinations used only by this package category
        {"Friends", "Goa", "India"},
        {"Friends", "Manali", "India"},
        {"Friends", "Gokarna", "India"},
        {"Friends", "Bangkok", "Thailand"},
        {"Friends", "Bali", "Indonesia"},
        {"Friends", "Barcelona", "Spain"},
        {"Friends", "Amsterdam", "Netherlands"},
        {"Friends", "Budapest", "Hungary"},
        {"Friends", "Rio de Janeiro", "Brazil"},
        {"Friends", "Istanbul", "Turkey"},
        // Couple: ten destinations used only by this package category
        {"Couple", "Munnar", "India"},
        {"Couple", "Coorg", "India"},
        {"Couple", "Alleppey", "India"},
        {"Couple", "Santorini", "Greece"},
        {"Couple", "Venice", "Italy"},
        {"Couple", "Kyoto", "Japan"},
        {"Couple", "Lucerne", "Switzerland"},
        {"Couple", "Hallstatt", "Austria"},
        {"Couple", "Hoi An", "Vietnam"},
        {"Couple", "Queenstown", "New Zealand"},
        // Honeymoon: ten destinations used only by this package category
        {"Honeymoon", "Kashmir", "India"},
        {"Honeymoon", "Andaman Islands", "India"},
        {"Honeymoon", "Lakshadweep", "India"},
        {"Honeymoon", "Maldives", "Maldives"},
        {"Honeymoon", "Bora Bora", "French Polynesia"},
        {"Honeymoon", "Seychelles", "Seychelles"},
        {"Honeymoon", "Mauritius", "Mauritius"},
        {"Honeymoon", "Fiji", "Fiji"},
        {"Honeymoon", "Amalfi Coast", "Italy"},
        {"Honeymoon", "Phuket", "Thailand"},
        // Solo: ten destinations used only by this package category
        {"Solo", "Pondicherry", "India"},
        {"Solo", "Darjeeling", "India"},
        {"Solo", "Kasol", "India"},
        {"Solo", "Chiang Mai", "Thailand"},
        {"Solo", "Seoul", "South Korea"},
        {"Solo", "Lisbon", "Portugal"},
        {"Solo", "Reykjavik", "Iceland"},
        {"Solo", "Edinburgh", "United Kingdom"},
        {"Solo", "Tbilisi", "Georgia"},
        {"Solo", "Cusco", "Peru"},
        // Adventure: ten destinations used only by this package category
        {"Adventure", "Rishikesh", "India"},
        {"Adventure", "Leh", "India"},
        {"Adventure", "Spiti Valley", "India"},
        {"Adventure", "Interlaken", "Switzerland"},
        {"Adventure", "Chamonix", "France"},
        {"Adventure", "Moab", "United States"},
        {"Adventure", "Banff", "Canada"},
        {"Adventure", "Pokhara", "Nepal"},
        {"Adventure", "Rotorua", "New Zealand"},
        {"Adventure", "Queen Elizabeth National Park", "Uganda"},
        // Luxury: ten destinations used only by this package category
        {"Luxury", "Udaipur", "India"},
        {"Luxury", "Jaisalmer", "India"},
        {"Luxury", "Alibaug", "India"},
        {"Luxury", "Monaco", "Monaco"},
        {"Luxury", "Abu Dhabi", "UAE"},
        {"Luxury", "Doha", "Qatar"},
        {"Luxury", "Cannes", "France"},
        {"Luxury", "Lake Como", "Italy"},
        {"Luxury", "Aspen", "United States"},
        {"Luxury", "Kyoto Luxury District", "Japan"},
        // Budget: ten destinations used only by this package category
        {"Budget", "Hampi", "India"},
        {"Budget", "McLeod Ganj", "India"},
        {"Budget", "Varkala", "India"},
        {"Budget", "Phnom Penh", "Cambodia"},
        {"Budget", "Siem Reap", "Cambodia"},
        {"Budget", "Hanoi", "Vietnam"},
        {"Budget", "Tirana", "Albania"},
        {"Budget", "Sarajevo", "Bosnia and Herzegovina"},
        {"Budget", "La Paz", "Bolivia"},
        {"Budget", "Marrakech", "Morocco"},
        // Beach: ten destinations used only by this package category
        {"Beach", "Varkala Beach", "India"},
        {"Beach", "Tarkarli", "India"},
        {"Beach", "Puri Beach", "India"},
        {"Beach", "Krabi", "Thailand"},
        {"Beach", "Langkawi", "Malaysia"},
        {"Beach", "Boracay", "Philippines"},
        {"Beach", "Palawan", "Philippines"},
        {"Beach", "Nusa Penida", "Indonesia"},
        {"Beach", "Gold Coast", "Australia"},
        {"Beach", "Zanzibar", "Tanzania"},
        // Wildlife: ten destinations used only by this package category
        {"Wildlife", "Jim Corbett National Park", "India"},
        {"Wildlife", "Kaziranga National Park", "India"},
        {"Wildlife", "Bandipur National Park", "India"},
        {"Wildlife", "Ranthambore National Park", "India"},
        {"Wildlife", "Gir National Park", "India"},
        {"Wildlife", "Periyar Tiger Reserve", "India"},
        {"Wildlife", "Serengeti", "Tanzania"},
        {"Wildlife", "Maasai Mara", "Kenya"},
        {"Wildlife", "Kruger National Park", "South Africa"},
        {"Wildlife", "Galapagos Islands", "Ecuador"},
        // Cultural: ten destinations used only by this package category
        {"Cultural", "Jaipur", "India"},
        {"Cultural", "Hampi Heritage Zone", "India"},
        {"Cultural", "Khajuraho", "India"},
        {"Cultural", "Athens", "Greece"},
        {"Cultural", "Cairo", "Egypt"},
        {"Cultural", "Petra", "Jordan"},
        {"Cultural", "Fez", "Morocco"},
        {"Cultural", "Oaxaca", "Mexico"},
        {"Cultural", "Luang Prabang", "Laos"},
        {"Cultural", "Angkor Archaeological Park", "Cambodia"},
        // Spiritual: ten destinations used only by this package category
        {"Spiritual", "Varanasi", "India"},
        {"Spiritual", "Rameswaram", "India"},
        {"Spiritual", "Tirupati", "India"},
        {"Spiritual", "Bodh Gaya", "India"},
        {"Spiritual", "Amritsar", "India"},
        {"Spiritual", "Madurai", "India"},
        {"Spiritual", "Lumbini", "Nepal"},
        {"Spiritual", "Jerusalem", "Israel"},
        {"Spiritual", "Mount Koya", "Japan"},
        {"Spiritual", "Mecca", "Saudi Arabia"},
        // Senior Citizen: ten destinations used only by this package category
        {"Senior Citizen", "Kodaikanal", "India"},
        {"Senior Citizen", "Mahabalipuram", "India"},
        {"Senior Citizen", "Nashik", "India"},
        {"Senior Citizen", "Wellington", "New Zealand"},
        {"Senior Citizen", "Bern", "Switzerland"},
        {"Senior Citizen", "Bath", "United Kingdom"},
        {"Senior Citizen", "Salzburg", "Austria"},
        {"Senior Citizen", "Bruges", "Belgium"},
        {"Senior Citizen", "Hobart", "Australia"},
        {"Senior Citizen", "Granada", "Spain"},
    };

    @Bean
    CommandLineRunner seed(UserRepository users, DestinationRepository destinations,
                           TravelPackageRepository packages, PasswordEncoder encoder) {
        return args -> {
            if (users.findByEmail("admin@travelease.com").isEmpty()) {
                AppUser admin = new AppUser();
                admin.setName("TravelEase Admin");
                admin.setEmail("admin@travelease.com");
                admin.setPassword(encoder.encode("Admin@123"));
                admin.setRole(Role.ADMIN);
                users.save(admin);
            }

            Map<String, Destination> destinationByName = destinations.findAll().stream()
                    .collect(Collectors.toMap(Destination::getName, d -> d, (a, b) -> a));

            // Add or update every destination with its own place-specific image URL.
            // The lock value is unique per destination so the image service returns distinct photos.
            for (int i = 0; i < CATEGORY_DATA.length; i++) {
                String[] row = CATEGORY_DATA[i];
                String name = row[1];
                Destination destination = destinationByName.get(name);
                if (destination == null) {
                    destination = new Destination();
                    destination.setName(name);
                }
                destination.setCountry(row[2]);
                destination.setDescription("Explore the highlights, local culture and experiences of " + name + ".");
                destination.setImageUrl(destinationImageUrl(name, row[2], i + 101));
                destination = destinations.save(destination);
                destinationByName.put(name, destination);
            }

            // Deactivate old auto-generated repeated packages without deleting booking history.
            Set<String> managedCategories = Set.of("Family", "Friends", "Couple", "Honeymoon", "Solo",
                    "Adventure", "Luxury", "Budget", "Beach", "Wildlife", "Cultural", "Spiritual", "Senior Citizen", "Friends & Family");
            for (TravelPackage oldPackage : packages.findAll()) {
                String title = oldPackage.getTitle() == null ? "" : oldPackage.getTitle();
                if (managedCategories.contains(oldPackage.getCategory()) &&
                        (title.endsWith(" Escape") || title.endsWith(" Explorer"))) {
                    oldPackage.setActive(false);
                    packages.save(oldPackage);
                }
            }

            Set<String> existingTitles = packages.findAll().stream()
                    .filter(TravelPackage::isActive)
                    .map(TravelPackage::getTitle)
                    .collect(Collectors.toSet());
            Map<String, String> descriptions = new HashMap<>();
            descriptions.put("Family", "Family-friendly sightseeing, comfortable stays and activities for all ages.");
            descriptions.put("Friends", "A lively group getaway with shared activities and local experiences.");
            descriptions.put("Couple", "A relaxed escape with romantic experiences and scenic sightseeing.");
            descriptions.put("Honeymoon", "A memorable romantic holiday with special experiences for two.");
            descriptions.put("Solo", "A flexible itinerary designed for independent travellers.");
            descriptions.put("Adventure", "Outdoor exploration and exciting activities for adventure lovers.");
            descriptions.put("Luxury", "Premium stays, curated experiences and extra comfort.");
            descriptions.put("Budget", "A value-friendly holiday with essential experiences.");
            descriptions.put("Beach", "Coastal relaxation, beach time and water activities.");
            descriptions.put("Wildlife", "Nature trails and wildlife-focused experiences.");
            descriptions.put("Cultural", "Local food, heritage, traditions and sightseeing.");
            descriptions.put("Spiritual", "Peaceful visits to spiritual and heritage places.");
            descriptions.put("Senior Citizen", "A comfortable pace, accessible sightseeing and relaxed stays.");
            Map<String, String> prices = new HashMap<>();
            prices.put("Family", "14999");
            prices.put("Friends", "15999");
            prices.put("Couple", "17999");
            prices.put("Honeymoon", "25999");
            prices.put("Solo", "12999");
            prices.put("Adventure", "19999");
            prices.put("Luxury", "39999");
            prices.put("Budget", "9999");
            prices.put("Beach", "16999");
            prices.put("Wildlife", "18999");
            prices.put("Cultural", "14999");
            prices.put("Spiritual", "11999");
            prices.put("Senior Citizen", "15999");
            Map<String, Integer> tripDays = new HashMap<>();
            tripDays.put("Family", 5);
            tripDays.put("Friends", 5);
            tripDays.put("Couple", 4);
            tripDays.put("Honeymoon", 5);
            tripDays.put("Solo", 4);
            tripDays.put("Adventure", 5);
            tripDays.put("Luxury", 5);
            tripDays.put("Budget", 3);
            tripDays.put("Beach", 4);
            tripDays.put("Wildlife", 4);
            tripDays.put("Cultural", 4);
            tripDays.put("Spiritual", 3);
            tripDays.put("Senior Citizen", 4);

            for (String[] row : CATEGORY_DATA) {
                String category = row[0];
                String destinationName = row[1];
                Destination destination = destinationByName.get(destinationName);
                String title = destinationName + " " + category + " Escape";
                if (existingTitles.contains(title)) continue;

                int tripLength = tripDays.get(category);
                TravelPackage travelPackage = new TravelPackage();
                travelPackage.setTitle(title);
                travelPackage.setCategory(category);
                travelPackage.setDestination(destination);
                travelPackage.setDays(tripLength);
                travelPackage.setNights(tripLength - 1);
                travelPackage.setPrice(new BigDecimal(prices.get(category)));
                travelPackage.setAvailableSeats(20);
                travelPackage.setDescription(descriptions.get(category) + " Destination: " + destinationName + ", " + destination.getCountry() + ".");
                travelPackage.setImageUrl(destination.getImageUrl());
                travelPackage.setItinerary(
                    "Day 1: Arrival and check-in at " + destinationName + "\n" +
                    "Day 2: Explore local highlights and attractions\n" +
                    "Day 3: Enjoy category-focused activities and local experiences\n" +
                    "Day " + tripLength + ": Leisure, checkout and departure"
                );
                travelPackage.setActive(true);
                packages.save(travelPackage);
                existingTitles.add(title);
            }

            // Refresh images on previously seeded packages too, so old rows show the new destination photo.
            for (TravelPackage travelPackage : packages.findAll()) {
                if (travelPackage.getDestination() != null &&
                        travelPackage.getDestination().getImageUrl() != null &&
                        managedCategories.contains(travelPackage.getCategory())) {
                    travelPackage.setImageUrl(travelPackage.getDestination().getImageUrl());
                    packages.save(travelPackage);
                }
            }
        };
    }

    private String destinationImageUrl(String name, String country, int uniqueLock) {
        String search = URLEncoder.encode(name + "," + country + ",landmark,travel", StandardCharsets.UTF_8)
                .replace("+", "%20");
        return "https://loremflickr.com/1200/800/" + search + "?lock=" + uniqueLock;
    }
}
