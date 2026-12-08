package com.adsule.aoc.days.Day07;

import java.awt.*;
import java.util.Map;

/**
 * Represents a fact like "SHOVEL is between F and C"
 */
class InBetweenFact extends Fact {
    final String a, b;

    public InBetweenFact(String a, String b) {
        this.a = a;
        this.b = b;
    }

    @Override
    Point resolve(Map<String, Fact> factForId) {
        Fact factA = factForId.get(a);
        if(factA == null) {
            throw new IllegalStateException("Could not find offset point: " + a);
        }

        Fact factB = factForId.get(b);
        if(factB == null) {
            throw new IllegalStateException("Could not find offset point: " + b);
        }

        Point pointA = factA.resolve(factForId);
        Point pointB = factB.resolve(factForId);

        return new Point(
                (pointA.x + pointB.x) / 2,
                (pointA.y + pointB.y) / 2
        );
    }
}
