package com.adsule.aoc.days;

import com.adsule.aoc.Day;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day05Test {

    private static final String INPUT = "[9] [*9] [/2] [1->9] [oct] [bksp]";
    private static final Day day5 = new Day05();

    @Test
    void testCombinations() {
        List<List<String>> combs = Day05.combinations(List.of("1", "2", "3", "4"), 3);
        assertEquals(4, combs.size());
    }

    @Test
    void simulator() {
        assertEquals(1, Day05.simulateCommands(List.of("[9]", "[oct]", "[bksp]")));
        assertEquals(5, Day05.simulateCommands(List.of("[9]", "[oct]", "[/2]")));
    }

    @Test
    void part1() {
        assertEquals(4268, day5.part1(List.of(INPUT)));
    }
}
