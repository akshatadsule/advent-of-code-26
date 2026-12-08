package com.adsule.aoc.days.Day07;

import java.awt.*;
import java.util.Map;

abstract class Fact {
    abstract Point resolve(Map<String, Fact> factForId);
}
