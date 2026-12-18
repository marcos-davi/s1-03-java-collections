package level1.exercise3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class CountryLoader {

    private static final String COUNTRIES_RESOURCE = "/countries.txt";

    public static Map<String, String> loadCountries() {
        Map<String, String> countriesMap = new HashMap<>();
        InputStream inputStream = CountryLoader.class.getResourceAsStream(COUNTRIES_RESOURCE);
        if (inputStream == null) {
            throw new IllegalStateException("Resource not found: " + COUNTRIES_RESOURCE);
        }
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmedLine = line.trim();
                if (trimmedLine.isEmpty()) {
                    continue;
                }
                String[] parts = trimmedLine.split("\\s+", 2);
                if (parts.length == 2) {
                    String country = parts[0].trim();
                    String capital = parts[1].trim();
                    countriesMap.put(country, capital);
                }
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Error reading " + COUNTRIES_RESOURCE + e);
        }

        return countriesMap;
    }
    public static String formatDisplayName(String value) {
        return value.replace('_', ' ');
    }
}

