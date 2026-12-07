package com.adsule.aoc.days;

import com.adsule.aoc.Day;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Day05 implements Day {
    @Override
    public int number() {
        return 5;
    }

    static List<List<String>> combinations(List<String> items, int k) {
        List<List<String>> result = new ArrayList<>();
        backtrack(items, k, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(List<String> items, int k, int start,
                                  List<String> current, List<List<String>> result) {
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < items.size(); i++) {
            current.add(items.get(i));
            backtrack(items, k, 0, current, result);
            current.removeLast();
        }
    }

    static int simulateCommands(List<String> commands) {
        int n = 0;

        for(String command : commands) {
            String internal = command.substring(1, command.length() - 1);

            if(internal.length() == 1) {
                n = Integer.parseInt(n + internal);
                continue;
            }

            if(internal.length() == 2) {
                char operator = internal.charAt(0);
                int operand = internal.charAt(1) - '0';

                if(operator == '/') {
                    n /= operand;
                } else if(operator == '*') {
                    n *= operand;
                }

                continue;
            }

            if(internal.contains("->")) {
                String[] split = internal.split("->");
                String a = split[0];
                String b = split[1];

                n = Integer.parseInt(String.valueOf(n).replace(a, b));
                continue;
            }

            if(internal.equals("oct")) {
                String numString = String.valueOf(n);
                n = Integer.parseInt(Integer.toString(Integer.parseInt(numString, 10), 8));
            }

            if(internal.equals("bksp")) {
                n /= 10;
            }
        }

        return n;
    }

    @Override
    public Object part1(List<String> input) {
        List<String> commands = List.of(input.getFirst().split(" "));

        List<List<String>> allPossibleCommands = new ArrayList<>();

        allPossibleCommands.addAll(combinations(commands, 1));
        allPossibleCommands.addAll(combinations(commands, 2));
        allPossibleCommands.addAll(combinations(commands, 3));

        Set<Integer> possibleOutputs = allPossibleCommands.parallelStream()
                .map(Day05::simulateCommands)
                .collect(Collectors.toSet());

        return possibleOutputs.stream().mapToInt(i -> i).sum();
    }
}
