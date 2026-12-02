package com.adsule.aoc.days;

import com.adsule.aoc.Day;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Day02 implements Day {
    // roygbv roygbv roygbv roygbv...

    private static final String ORDER = "roygbv";

    private static int mapToIndex(char c) {
        return ORDER.indexOf(c) + 1;
    }

    @Override
    public int number() {
        return 2;
    }

    @Override
    public Object part1(List<String> input) {
        char[] program = input.getFirst().toCharArray();

        int current = mapToIndex('r');
        int distance = 0;

        for(char nextWaypoint : program) {
            int next = mapToIndex(nextWaypoint);

            if(next > current) {
                distance += next - current;
            } else {
                distance += (6 - current + next);
            }

            current = next;
        }

        return distance;
    }

    @Override
    public Object part2(List<String> input) {
        String program = input.getFirst();

        String optimal = program.chars()
                .mapToObj(ch -> (char) ch)
                .sorted(Comparator.comparingInt((Character ch) -> ch == 'r' ? 7 : mapToIndex(ch)).reversed())
                .map(Object::toString)
                .collect(Collectors.joining());

        return part1(List.of(optimal));
    }
}
