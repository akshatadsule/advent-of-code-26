package com.adsule.aoc;

import java.util.List;

public interface Day {
    int number();

    default Object part1(List<String> input) {
        return "not solved yet"; 
    };

    default Object part2(List<String> input) {
        return "not solved yet";
    }
}
