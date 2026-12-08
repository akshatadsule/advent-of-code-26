package com.adsule.aoc.days;

import com.adsule.aoc.Day;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day05Test {

    private static final String INPUT = "[9] [*9] [/2] [1->9] [oct] [bksp]";
    private static final Day day5 = new Day05();

    @Test
    void part1() {
        assertEquals(4268L, day5.part1(List.of(INPUT)));
    }

    @Test
    void part2() {
        assertEquals(35332647L, day5.part2(List.of(INPUT)));
    }
}
