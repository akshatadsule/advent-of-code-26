package com.adsule.aoc.days;

import com.adsule.aoc.Day;

import java.util.List;

public class Day03 implements Day {
    @Override
    public int number() {
        return 3;
    }

    private int countSquares(List<String> input, int y, int x, int h, int w) {
        int total = 0;

        for(int length = 1; length < w; ++length) {
            int y2 = y + length;
            int x2 = x + length;

            if(y2 >= h || x2 >= w) {
                break;
            }

            boolean allMarked = true;

            allMarked &= input.get(y).charAt(x) == '#';
            allMarked &= input.get(y2).charAt(x) == '#';
            allMarked &= input.get(y).charAt(x2) == '#';
            allMarked &= input.get(y2).charAt(x2) == '#';

            if(allMarked) {
                total++;
            }
        }

        return total;
    }

    @Override
    public Object part1(List<String> input) {
        int h = input.size();
        int w = input.getFirst().length();

        int total = 0;

        for(int y = 0; y < h; y++) {
            for(int x = 0; x < w; x++) {
                total += countSquares(input, y, x, h, w);
            }
        }

        return total;
    }
}
