package com.adsule.aoc;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import com.adsule.aoc.days.*;
import com.adsule.aoc.days.Day07.Day07;

public class AdventOfCode {
    private static final Path INPUTS = Path.of("inputs");

    private static final List<Day> DAYS = List.of(
            new Day01(),
            new Day02(),
            new Day03(),
            new Day04(),
            new Day05(),
            new Day06(),
            new Day07()
    );

    static void main(String[] args) throws IOException {
        for (Day day : selectDays(args)) {
            run(day);
        }
    }

    private static List<Day> selectDays(String[] args) {
        if (args.length == 0) {
            return List.of(DAYS.getLast());
        }
        if (args[0].equals("all")) {
            return DAYS;
        }

        int number = Integer.parseInt(args[0]);
        return DAYS.stream()
            .filter(day -> day.number() == number)
            .findFirst()
            .map(List::of)
            .orElseThrow(() -> new IllegalArgumentException("Day " + number + " is not in DAYS"));
    }

    private static void run(Day day) throws IOException {
        List<String> input = Files.readAllLines(INPUTS.resolve("d" + day.number() + ".txt"));
        System.out.println("Day " + day.number());
        System.out.println("  Part 1: " + day.part1(input));
        System.out.println("  Part 2: " + day.part2(input));
    }
}
