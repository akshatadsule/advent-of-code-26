package com.adsule.aoc.days;

import org.junit.jupiter.api.Named;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day03Test {

    private static final List<String> EX_1_1 = """
            #...#
            .....
            .....
            .....
            #...#
            """.lines().toList();

    private static final List<String> EX_1_2 = """
            .#..#
            .....
            .....
            .#..#
            .....
            """.lines().toList();

    private static final List<String> EX_1_3 = """
            .....
            .....
            .##..
            .##..
            .....
            """.lines().toList();

    private static final List<String> EX_1_4 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """.lines().toList();

    private static final List<String> EX_2_1 = """
            #..#
            .##.
            .##.
            #..#
            """.lines().toList();

    private static final List<String> EX_2_2 = """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """.lines().toList();

    private static final List<String> EX_2_3 = """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """.lines().toList();

    private static final List<String> EX_2_4 = """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """.lines().toList();

    private static final List<String> EX_5_1 = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """.lines().toList();

    private static final List<String> EX_30_1 = """
            #####
            #####
            #####
            #####
            #####
            """.lines().toList();

    private static final Day03 day3 = new Day03();

    /** Pairs each example with its expected value; the name shows up in the test report. */
    private static Arguments example(String name, int expected, List<String> input) {
        return Arguments.of(expected, Named.of(name, input));
    }

    static Stream<Arguments> part1Examples() {
        return Stream.of(
                example("EX_1_1", 1, EX_1_1),
                example("EX_1_2", 1, EX_1_2),
                example("EX_1_3", 1, EX_1_3),
                example("EX_1_4", 1, EX_1_4),
                example("EX_2_1", 2, EX_2_1),
                example("EX_2_2", 2, EX_2_2),
                example("EX_2_3", 2, EX_2_3),
                example("EX_2_4", 2, EX_2_4),
                example("EX_5_1", 5, EX_5_1),
                example("EX_30_1", 30, EX_30_1));
    }

    @Nested
    class Part1 {
        @ParameterizedTest(name = "{1} -> {0}")
        @MethodSource("com.adsule.aoc.days.Day03Test#part1Examples")
        void part1(int expected, List<String> input) {
            assertEquals(expected, day3.part1(input));
        }
    }
}
