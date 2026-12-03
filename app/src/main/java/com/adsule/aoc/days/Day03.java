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

    private int countSquaresInAllDirections(List<String> input, int y, int x, int h, int w) {
        int total = 0;

        for(int dy = 0; y + dy < h; dy++) {
            for(int dx = 0; x + dx < w; dx++) {
                if(dx == 0 && dy == 0) {
                    continue;
                }

                // avoid counterclockwise duplicates
                if(dy > 0 && dx == 0) {
                    continue;
                }

                // check if we have another corner
                if(input.get(y + dy).charAt(x + dx) != '#') {
                    continue;
                }

                // have a corner, see if we can find the other two
                int cornerX = x - dy;
                int cornerY = y + dx;

                if(cornerX >= w || cornerX < 0 || cornerY >= h || cornerY < 0 || input.get(cornerY).charAt(cornerX) != '#') {
                    continue;
                }

                cornerX += dx;
                cornerY += dy;

                if(cornerX >= w || cornerX < 0 || cornerY >= h || cornerY < 0 || input.get(cornerY).charAt(cornerX) != '#') {
                    continue;
                }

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
                if(input.get(y).charAt(x) == '#') {
                    total += countSquares(input, y, x, h, w);
                }
            }
        }

        return total;
    }

    @Override
    public Object part2(List<String> input) {
        int h = input.size();
        int w = input.getFirst().length();

        int total = 0;

        for(int y = 0; y < h - 1; y++) {
            for(int x = 0; x < w - 1; x++) {
                if(input.get(y).charAt(x) == '#') {
                    total += countSquaresInAllDirections(input, y, x, h, w);
                }
            }
        }

        return total;
    }
}
