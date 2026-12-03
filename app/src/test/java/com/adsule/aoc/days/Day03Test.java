package com.adsule.aoc.days;

import org.junit.jupiter.api.Named;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day03Test {

    private static final List<String> EX1 = """
            #...#
            .....
            .....
            .....
            #...#
            """.lines().toList();

    private static final List<String> EX2 = """
            .#..#
            .....
            .....
            .#..#
            .....
            """.lines().toList();

    private static final List<String> EX3 = """
            .....
            .....
            .##..
            .##..
            .....
            """.lines().toList();

    private static final List<String> EX4 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """.lines().toList();

    private static final List<String> EX5 = """
            #..#
            .##.
            .##.
            #..#
            """.lines().toList();

    private static final List<String> EX6 = """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """.lines().toList();

    private static final List<String> EX7 = """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """.lines().toList();

    private static final List<String> EX8 = """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """.lines().toList();

    private static final List<String> EX9 = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """.lines().toList();

    private static final List<String> EX10 = """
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
                example("EX1", 1, EX1),
                example("EX2", 1, EX2),
                example("EX3", 1, EX3),
                example("EX4", 1, EX4),
                example("EX5", 2, EX5),
                example("EX6", 2, EX6),
                example("EX7", 2, EX7),
                example("EX8", 2, EX8),
                example("EX9", 5, EX9),
                example("EX10", 30, EX10));
    }

    static Stream<Arguments> part2Examples() {
        return Stream.of(

        );
    }

    @ParameterizedTest(name = "{1} -> {0}")
    @MethodSource("part1Examples")
    void part1(int expected, List<String> input) {
        assertEquals(expected, day3.part1(input));
    }
    }

}
