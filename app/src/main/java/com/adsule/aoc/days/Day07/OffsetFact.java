package com.adsule.aoc.days.Day07;

import java.awt.*;
import java.util.Map;

/**
 * Represents a fact like "B is +17,-161 from A"
 */
class OffsetFact extends Fact {
    private final Point offset;
    private final String offsetFrom;

    public OffsetFact(Point offset, String offsetFrom) {
        this.offset = offset;
        this.offsetFrom = offsetFrom;
    }

    @Override
    Point resolve(Map<String, Fact> factForId) {
        Fact offsetFromFact = factForId.get(offsetFrom);
        if(offsetFromFact == null) {
            throw new IllegalStateException("Could not find offset point: " + offsetFrom);
        }

        Point offsetFromPoint = offsetFromFact.resolve(factForId);

        Point point = new Point(offsetFromPoint);
        point.translate(offset.x, offset.y);

        return point;
    }
}
