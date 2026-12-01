package com.adsule.aoc.days;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class Day01Test {
    private static final List<String> EXAMPLE = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """.lines().toList();

    private final Day01 day = new Day01();

    @Test
    void part1() {
        assertEquals(186276L, day.part1(EXAMPLE));
    }

    @Test 
    void part2() {
        assertEquals(193050L, day.part2(EXAMPLE));
    }
}
