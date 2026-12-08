package com.adsule.aoc.days;

import com.adsule.aoc.Day;
import com.adsule.aoc.days.Day07.Day07;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day07Test {
    private static final List<String> INPUT = """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
            """.lines().toList();

    private static final Day day7 = new Day07();

    @Test
    void part1() {
        Point shovelPoint = new Point(10185,13797);
        assertEquals(shovelPoint, day7.part1(INPUT));
    }
}
