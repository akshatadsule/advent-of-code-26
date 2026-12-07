package com.adsule.aoc.days;

import com.adsule.aoc.Day;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day06Test {
    private static final List<String> input = """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
            """.lines().toList();

    private static final Day day6 = new Day06();

    @Test
    void part1() {
        assertEquals(6, day6.part1(input));
    }

    @Test
    void part2() {
        assertDoesNotThrow(() -> day6.part2(input));
    }
}
