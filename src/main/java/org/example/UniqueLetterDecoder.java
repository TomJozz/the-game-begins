package org.example;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class UniqueLetterDecoder {

    public static String extractUniqueLetters(String input) {
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for (char c : input.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        StringBuilder result = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (frequencyMap.get(c) == 1) {
                result.append(c);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        try {
            String fileContent = DatasetReader.readFromResource("/hyperskill-dataset.txt");
            String decoded = extractUniqueLetters(fileContent);

            System.out.println("Decoded message:");
            System.out.println(decoded);
        } catch (IOException e) {
            System.err.println("Error reading dataset: " + e.getMessage());
        }
    }
}
