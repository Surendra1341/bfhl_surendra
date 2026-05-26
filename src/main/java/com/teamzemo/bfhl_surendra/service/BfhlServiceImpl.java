package com.teamzemo.bfhl_surendra.service;

import com.teamzemo.bfhl_surendra.config.BfhlProperties;
import com.teamzemo.bfhl_surendra.dto.BfhlRequest;
import com.teamzemo.bfhl_surendra.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final BigInteger TWO = BigInteger.valueOf(2);

    private final BfhlProperties properties;

    public BfhlServiceImpl(BfhlProperties properties) {
        this.properties = properties;
    }

    @Override
    public BfhlResponse process(BfhlRequest request) {
        if (request == null || request.data() == null) {
            throw new IllegalArgumentException("Request body must contain a data array.");
        }

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        List<Character> alphabeticalCharacters = new ArrayList<>();
        BigInteger sum = BigInteger.ZERO;

        for (String item : request.data()) {
            String value = item == null ? "" : item;
            collectAlphabeticalCharacters(value, alphabeticalCharacters);

            if (isInteger(value)) {
                BigInteger number = new BigInteger(value);
                sum = sum.add(number);
                if (number.mod(TWO).equals(BigInteger.ZERO)) {
                    evenNumbers.add(value);
                } else {
                    oddNumbers.add(value);
                }
            } else if (isAlphabetic(value)) {
                alphabets.add(value.toUpperCase(Locale.ROOT));
            } else {
                specialCharacters.add(value);
            }
        }

        return new BfhlResponse(
                true,
                userId(),
                properties.email(),
                properties.rollNumber(),
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                sum.toString(),
                alternatingCapsReverse(alphabeticalCharacters)
        );
    }

    private String userId() {
        return properties.fullName()
                .trim()
                .toLowerCase(Locale.ROOT)
                .replaceAll("\\s+", "_")
                + "_"
                + properties.dateOfBirth();
    }

    private static boolean isInteger(String value) {
        return value.matches("-?\\d+");
    }

    private static boolean isAlphabetic(String value) {
        return !value.isBlank() && value.chars().allMatch(Character::isLetter);
    }

    private static void collectAlphabeticalCharacters(String value, List<Character> characters) {
        for (char character : value.toCharArray()) {
            if (Character.isLetter(character)) {
                characters.add(character);
            }
        }
    }

    private static String alternatingCapsReverse(List<Character> characters) {
        Collections.reverse(characters);
        StringBuilder result = new StringBuilder(characters.size());
        for (int index = 0; index < characters.size(); index++) {
            char character = characters.get(index);
            if (index % 2 == 0) {
                result.append(Character.toUpperCase(character));
            } else {
                result.append(Character.toLowerCase(character));
            }
        }
        return result.toString();
    }
}
