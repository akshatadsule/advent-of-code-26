package com.adsule.aoc.days;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.adsule.aoc.Day;

public class Day04 implements Day {

    @Override
    public int number() {
        return 4;
    }

    private Optional<String> canMatchPattern(String pattern, String code) {
        StringBuilder newPattern = new StringBuilder(pattern);
        for(int i = 0; i < code.length(); i++) {
            char codeC = code.charAt(i);
            char patternC = pattern.charAt(i);

            if(codeC == patternC || codeC == '?' || patternC == '?') {
                if(codeC == '?') {
                    continue;
                }
                newPattern.setCharAt(i, codeC);
            } else {
                return Optional.empty();
            }
        }

        return Optional.of(newPattern.toString());
    }

    private int findMinPatternSize(String code) {
        for(int i = 1; i < code.length(); i++) {
            String pattern = "?".repeat(i);

            boolean allMatch = true;

            for(int j = 0; j < code.length(); j += i) {
                int endIndex = Math.min(j + i, code.length());
                String subString = code.substring(j, endIndex);

                Optional<String> newPattern = canMatchPattern(pattern, subString);
                if(newPattern.isPresent()) {
                    pattern = newPattern.get();
                } else {
                    allMatch = false;
                    break;
                }
            }

            if(allMatch) {
                return i;
            }
        }

        return code.length(); // should never hit
    }

    @Override
    public Object part1(List<String> input) {
        return input.stream()
            .mapToInt(this::findMinPatternSize)
            .sum();
    }

    @Override 
    public Object part2(List<String> input) {
        String combinedInput = input.stream()
        .collect(Collectors.joining());

        return part1(List.of(combinedInput));
    }
}
