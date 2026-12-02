package com.adsule.aoc.days;

import com.adsule.aoc.Day;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day02Test {
    private static final Day day2 = new Day02();

    @Test
    void testPart1E1() {
        assertEquals(11, day2.part1(List.of("roygbv")));
    }

    @Test
    void testPart1E2() {
        assertEquals(30, day2.part1(List.of("vbgyor")));
    }

    @Test
    void testPart1E3() {
        assertEquals(35, day2.part1(List.of("vvvvvv")));
    }

    @Test
    void testPart2E1() {
        assertEquals(32, day2.part2(List.of("rybryb")));
    }

    @Test
    void testPart2E2() {
        assertEquals(55, day2.part2(List.of("groovyyoyo")));
    }

    @Test
    void testPart2E3() {
        assertEquals(103, day2.part2(List.of("roygbvroygbvroygbv")));
    }

    @Test
    void testPart2E4() {
        assertEquals(33, day2.part2(List.of("vrvbvg")));
    }
}
