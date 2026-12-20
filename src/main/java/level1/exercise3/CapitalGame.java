package level1.exercise3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Locale;


public class CapitalGame {
    public static final int QUESTIONS_PER_GAME = 10;
    private final Map<String, String> countries;
    private final Random random;

    public CapitalGame(Map<String, String> countries) {
        this(countries, new Random());
    }

    public CapitalGame(Map<String, String> countries, Random random) {
        Objects.requireNonNull(countries, "Countries map cannot be null");
        if (countries.isEmpty()) {
            throw new IllegalArgumentException("Countries cannot be empty");
        }
        this.countries = countries;
        this.random = Objects.requireNonNull(random, "Random instance cannot be null");
    }

    public List<String> selectRandomCountries() {
        List<String> keys = new ArrayList<>(countries.keySet());
        Collections.shuffle(keys, random);
        int questionCount = Math.min(QUESTIONS_PER_GAME, keys.size());
        return new ArrayList<>(keys.subList(0, questionCount));
    }

    public String getFormattedCountryName(String countryKey) {
        return CountryLoader.formatDisplayName(countryKey);
    }

    public String getCapitalFor(String countryKey) {
        return countries.get(countryKey);
    }

    public boolean isCorrectAnswer(String countryKey, String userAnswer) {
        String expectedCapital = countries.get(countryKey);
        if (expectedCapital == null || userAnswer == null) {
            return false;
        }
        return normalize(expectedCapital).equals(normalize(userAnswer));
    }

    private String normalize(String value) {
        return CountryLoader.formatDisplayName(value)
                .trim()
                .replaceAll("\\s+", " ")
                .toLowerCase(Locale.ROOT);
    }
}
