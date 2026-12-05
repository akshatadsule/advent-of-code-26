package com.adsule.aoc.days;

import java.util.List;
import java.util.stream.IntStream;

import com.adsule.aoc.Day;

public class Day04 implements Day {

    @Override
    public int number() {
        return 4;
    }

    private static boolean hasPeriod(String code, int length) {
        for(int offset = 0; offset < length; offset++) {
            char expected = '?';
            for(int j = offset; j < code.length(); j += length) {
                char c = code.charAt(j);
                if(c == '?') {
                    continue;
                }
                if(expected == '?') {
                    expected = c;
                } else if (c != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    private int findMinPatternSize(String code) {
        return IntStream.range(1, code.length())
                .filter(length -> hasPeriod(code, length))
                .findFirst()
                .orElse(-1);
    }

    @Override
    public Object part1(List<String> input) {
        return input.stream()
            .mapToInt(this::findMinPatternSize)
            .sum();
    }

    @Override 
    public Object part2(List<String> input) {
        String combinedInput = String.join("", input);
        return findMinPatternSize(combinedInput);
    }
}
