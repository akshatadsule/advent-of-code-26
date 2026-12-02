package com.adsule.aoc.days;

import com.adsule.aoc.Day;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day02Test {
    private static final Day day2 = new Day02();

    @Nested
    class Part1 {
        @Test
        void testE1() {
            assertEquals(16, day2.part1(List.of("obbvb")));
        }

        @Test
        void testE2() {
            assertEquals(11, day2.part1(List.of("roygbv")));
        }

        @Test
        void testE3() {
            assertEquals(30, day2.part1(List.of("vbgyor")));
        }

        @Test
        void testE4() {
            assertEquals(35, day2.part1(List.of("vvvvvv")));
        }
    }

    @Nested
    class Part2 {
        @Test
        void testE1() {
            assertEquals(32, day2.part2(List.of("rybryb")));
        }

        @Test
        void testE2() {
            assertEquals(33, day2.part2(List.of("vrvbvg")));
        }

        @Test
        void testE3() {
            assertEquals(55, day2.part2(List.of("groovyyoyo")));
        }

        @Test
        void testE4() {
            assertEquals(103, day2.part2(List.of("roygbvroygbvroygbv")));
        }
    }
}
