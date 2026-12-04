package com.adsule.aoc;

import java.util.List;

import org.junit.jupiter.api.Named;
import org.junit.jupiter.params.provider.Arguments;

public class TestUtils {
    /**
     * Pairs each example with its expected value; the name shows up in the test
     * report.
     */
    public static Arguments example(String name, int expected, List<String> input) {
        return Arguments.of(expected, Named.of(name, input));
    }
}
