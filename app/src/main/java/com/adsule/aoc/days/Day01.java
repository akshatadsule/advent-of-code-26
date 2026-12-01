package com.adsule.aoc.days;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.adsule.aoc.Day;

public class Day01 implements Day {

    @Override
    public int number() {
        return 1;
    }

    @Override 
    public Object part1(List<String> input) {
        return input.stream()
            .map(Long::parseLong)
            .collect(Collectors.groupingBy(id -> id, Collectors.counting()))
            .entrySet().stream()
            .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
            .map(Map.Entry::getKey)
            .limit(3)
            .reduce(1L, (a, b) -> a * b);
    }

    @Override 
    public Object part2(List<String> input) {
        return input.stream()
            .map(Long::parseLong)
            .collect(Collectors.groupingBy(id -> id, Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .limit(3)
            .reduce(1L, (a, b) -> a * b);
    }

}
