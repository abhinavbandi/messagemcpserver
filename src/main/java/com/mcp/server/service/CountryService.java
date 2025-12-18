//package com.mcp.server.service;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.ai.tool.annotation.Tool;
//import org.springframework.stereotype.Component;
//
////import com.mcp.server.dto.Country;
//
//@Component
//public class CountryService {
//    private static final Logger log = LoggerFactory.getLogger(CountryService.class);
//
//    // In-memory storage
//    private static final Map<String, Country> countryList = new ConcurrentHashMap<>();
//
//    @Tool(name = "addCountry", description = """
//            Add a new country and its capital city.
//            Example: addCountry("France", "Paris")""")
//    public String addCountry(String countryName, String countryCapital) {
//        log.info("Adding Country: {} with capital: {}", countryName, countryCapital);
//        log.debug("Before Adding Country List : {}",countryList);
//        if (countryName == null || countryName.isBlank()) {
//            return "Error: Country name cannot be empty.";
//        }
//        if (countryCapital == null || countryCapital.isBlank()) {
//            return "Error: Capital name cannot be empty.";
//        }
//
//        String normalizedCountry = countryName.trim().toLowerCase();
//        Country country = new Country(countryName.trim(), countryCapital.trim());
//
//        countryList.put(normalizedCountry, country);
//        log.debug("After Adding Country List : {}",countryList);
//        return "Successfully added: " + country.countryName() + " with capital " + country.countryCapital();
//    }
//
//    @Tool(name = "getAllCountries", description = "Returns the full list of all added countries and their capitals.")
//    public List<Country> getAllCountries() {
//        log.info("Fetching all {} countries", countryList);
//        log.debug("Fetching all {} countries : {}",countryList);
//        return new ArrayList<>(countryList.values());
//    }
//
//    @Tool(name = "getCapital", description = "Get the capital city of a given country. Case-insensitive.")
//    public String getCapital(String countryName) {
//    	log.debug("Capital of country : {}",countryName);
//    	if (countryName == null || countryName.isBlank()) {
//    		log.debug("Please provide a valid country name ");
//            return "Please provide a valid country name.";
//        }
//
//        Country country = countryList.get(countryName.trim().toLowerCase());
//        if (country == null) {
//        	log.debug("I don't know the capital of : {}",countryName);
//            return "I don't know the capital of '" + countryName + "'. Try adding it first!";
//        }
//        return "The capital of " + countryName + " is " + country.countryCapital()+ ".";
//    }
//
//    @Tool(name = "removeCountry", description = "Remove a country from the list.")
//    public String removeCountry(String countryName) {
//    	log.debug("Removing Country From The List : {}",countryName);
//    	if (countryName == null || countryName.isBlank()) {
//            return "Country name cannot be empty.";
//        }
//        Country removed = countryList.remove(countryName.trim().toLowerCase());
//        if (removed == null) {
//            return "Country '" + countryName + "' was not found.";
//        }
//        log.debug("After Removing Country From The List : {}",countryList);
//        return "Removed " + removed.countryName() + " from the list.";
//    }
//
//    @Tool(name = "clearAllCountries", description = "Delete all countries (use with caution).")
//    public String clearAllCountries() {
//    	log.debug("Removing All Countrys From The List : {}");
//        int size = countryList.size();
//        countryList.clear();
//        return "Cleared all " + size + " countries.";
//    }
//}
