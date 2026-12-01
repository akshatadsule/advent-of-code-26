package com.adsule.aoc.days;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class Day01Test {
    private static final List<String> EXAMPLE = """
            1000
            2000
            3000

            4000

            5000
            6000

            7000
            8000
            9000

            10000
            """.lines().toList();

    private final Day01 day = new Day01();

    @Test
    void part1() {
        assertEquals(24000, day.part1(EXAMPLE));
    }
}
