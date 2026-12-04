package com.adsule.aoc.days;

import static com.adsule.aoc.TestUtils.example;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import com.adsule.aoc.Day;

public class Day04Test {

    private static Day day4 = new Day04();

    private static Stream<Arguments> part1Examples(){
        return  Stream.of(
        example("EX1", 3, List.of("rgbrgbrgbr")),
        example("EX2", 2, List.of("?rv")),
        example("EX3", 5, List.of("o??v???y")),
        example("EX4", 1, List.of("??b?????")),
        example("EX5", 1, List.of("???")));
    }

    @ParameterizedTest(name = "{1} -> {0}")
    @MethodSource("part1Examples")
    void part1(int expected, List<String> input) {
        assertEquals(expected, day4.part1(input));
    }

    @Test 
    void part2() {
        List<String> input = """
        rro??
        ?g
        ?g???
        ??r?????
        ??g?
        ??
        yy?v?o
        ???v
        b?g??
        ?y??v?or
        ????r?o
        ??
        ?????
        ?r??v?r
        """.lines().toList();

        assertEquals(16, day4.part2(input));
    }
}
