package com.adsule.aoc.days;

import com.adsule.aoc.Day;

import java.util.*;

public class Day06 implements Day {
    @Override
    public int number() {
        return 6;
    }

    private Map<Integer, Set<Integer>> buildGraph(List<String> input) {
        Map<Integer, Set<Integer>> graph = new HashMap<>();

        for(String instruction : input) {
            String[] rootAndConnections = instruction.split("-");

            Integer root = Integer.parseInt(rootAndConnections[0]);
            List<Integer> connections = Arrays.stream(rootAndConnections[1].split(","))
                    .map(Integer::parseInt)
                    .toList();

            graph.computeIfAbsent(root, HashSet::new);
            for(Integer connection : connections) {
                graph.computeIfAbsent(connection, HashSet::new);

                graph.get(root).add(connection);
                graph.get(connection).add(root);
            }
        }

        return graph;
    }

    @Override
    public Object part1(List<String> input) {

        Map<Integer, Set<Integer>> graph = buildGraph(input);

        // corners are going to be nodes with a degree of 2
        List<Integer> corners = graph.entrySet().stream()
                .filter(entry -> entry.getValue().size() == 2)
                .map(Map.Entry::getKey)
                .toList();

        System.out.printf("[debug] Corners: %s%n", corners);

        List<Set<Integer>> adjSets = new ArrayList<>();
        List<Set<Integer>> visitedSets = new ArrayList<>();

        corners.forEach(corner -> {
            adjSets.add(new HashSet<>(Set.of(corner)));
            visitedSets.add(new HashSet<>());
        });
        
        int counter = 0;

        while(true) {
            counter++;
            // check if we have a common element by doing set intersection on all the adj sets
            Set<Integer> intersection = adjSets.stream()
                    .skip(1)
                    .collect(
                            () -> new HashSet<>(adjSets.getFirst()),
                            Set::retainAll,
                            Set::retainAll
                    );

            if(!intersection.isEmpty()) {
                if(intersection.size() != 1) {
                    throw new IllegalStateException("Multiple points found equidistant from center");
                }
                System.out.println("[debug] manhattan distance to center = " + (counter + 1));
                return intersection.stream().findFirst().get();
            }

            // next BFS step
            for(int i = 0; i < adjSets.size(); i++) {
                Set<Integer> adjSet = adjSets.get(i);
                Set<Integer> visited = visitedSets.get(i);

                visited.addAll(adjSet);
                Set<Integer> newAdj = new HashSet<>();

                for(Integer node : adjSet) {
                    newAdj.addAll(graph.get(node));
                }

                adjSet.addAll(newAdj);
                adjSet.removeAll(visited);
            }
        }
    }
}
