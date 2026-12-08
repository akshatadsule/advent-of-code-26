package com.adsule.aoc.days;

import com.adsule.aoc.Day;

import java.util.*;

public class Day05 implements Day {
    @Override
    public int number() {
        return 5;
    }

    Set<Long> possibleValues(Collection<String> commands, int maxDegree) {
        Set<Long> adj = new HashSet<>();
        adj.add(0L);

        Set<Long> visited = new HashSet<>();

        int degree = 0;
        while(!adj.isEmpty() && (degree <= maxDegree || maxDegree == -1)) {
            Set<Long> newAdj = new HashSet<>();

            for(Long n : adj) {
                visited.add(n);
                for(String command : commands) {
                    long value = applyCommand(n, command);
                    if(value < 10000) {
                        newAdj.add(value);
                    }

                }
            }

            adj.addAll(newAdj);
            adj.removeAll(visited);

            degree++;
        }

        return visited;
    }

    static long applyCommand(long n, String command) {
        String internal = command.substring(1, command.length() - 1);

        if(internal.length() == 1) {
            return Long.parseLong(n + internal);
        }

        if(internal.length() == 2) {
            char operator = internal.charAt(0);
            long operand = internal.charAt(1) - '0';

            if(operator == '/') {
                return n / operand;
            } else if(operator == '*') {
                return n * operand;
            }
        }

        if(internal.contains("->")) {
            String[] split = internal.split("->");
            String a = split[0];
            String b = split[1];

            n = Long.parseLong(String.valueOf(n).replace(a, b));
            return n;
        }

        if(internal.equals("oct")) {
            String numString = String.valueOf(n);
            n = Long.parseLong(Long.toString(Long.parseLong(numString, 10), 8));
            return n;
        }

        if(internal.equals("bksp")) {
            return n / 10;
        }

        System.err.println("Invalid command: " + command);
        return -1;
    }

    @Override
    public Object part1(List<String> input) {
        List<String> commands = List.of(input.getFirst().split(" "));

        return possibleValues(commands, 3).stream().mapToLong(n -> n).sum();
    }

    @Override
    public Object part2(List<String> input) {
        List<String> commands = List.of(input.getFirst().split(" "));

        return possibleValues(commands, -1).stream().mapToLong(n -> n).sum();
    }
}
