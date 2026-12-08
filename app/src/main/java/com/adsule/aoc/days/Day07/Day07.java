package com.adsule.aoc.days.Day07;

import com.adsule.aoc.Day;

import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day07 implements Day {
    private static final Pattern DIRECT =
            Pattern.compile("(?<id>[A-Z]+) is at (?<x>\\d+),(?<y>\\d+)");
    private static final Pattern OFFSET =
            Pattern.compile("(?<id>[A-Z]+) is (?<offsetX>[+-]\\d+),(?<offsetY>[+-]\\d+) from (?<offsetFrom>[A-Z]+)");
    private static final Pattern IN_BETWEEN =
            Pattern.compile("(?<id>[A-Z]+) is between (?<idA>[A-Z]+) and (?<idB>[A-Z]+)");

    @Override
    public int number() {
        return 7;
    }

    @Override
    public Object part1(List<String> input) {
        Map<String, Fact> facts = new HashMap<>();

        for(String line : input) {
            Matcher m;
            if((m = DIRECT.matcher(line)).matches()) {
                String id = m.group("id");
                int x = Integer.parseInt(m.group("x"));
                int y = Integer.parseInt(m.group("y"));

                facts.put(id, new DirectFact(new Point(x, y)));
                continue;
            }

            if((m = OFFSET.matcher(line)).matches()) {
                String id = m.group("id");
                int offsetX = Integer.parseInt(m.group("offsetX"));
                int offsetY = Integer.parseInt(m.group("offsetY"));
                String offsetFrom = m.group("offsetFrom");

                facts.put(id, new OffsetFact(new Point(offsetX, offsetY), offsetFrom));
                continue;
            }

            if((m = IN_BETWEEN.matcher(line)).matches()) {
                String id = m.group("id");
                String idA = m.group("idA");
                String idB = m.group("idB");

                facts.put(id, new InBetweenFact(idA, idB));
            }
        }

        return facts.get("SHOVEL").resolve(facts);
    }
}
