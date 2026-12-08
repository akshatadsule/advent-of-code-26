package com.adsule.aoc.days.Day07;

import java.awt.*;
import java.util.Map;

/**
 * Represents a fact like "A is at 10606,13707"
 */
public class DirectFact extends Fact {
    private final Point point;

    DirectFact(Point point) {
        this.point = point;
    }

    @Override
    Point resolve(Map<String, Fact> factForId) {
        return point;
    }
}
