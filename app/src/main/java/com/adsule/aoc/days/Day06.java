package com.adsule.aoc.days;

import com.adsule.aoc.Day;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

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

    @Override
    public Object part2(List<String> input) {
        var graph = buildGraph(input);

        List<Integer> corners =  graph.entrySet().stream()
                .filter(e -> e.getValue().size() == 2)
                .map(Map.Entry::getKey)
                .toList();

        int rootCorner = corners.getFirst();

        Set<Integer> availableCorners = new HashSet<>(corners);
        availableCorners.remove(rootCorner);

        // bfs from root to find an adjacent corner
        Map<Integer, Integer> distanceFromRoot = new HashMap<>();

        bfs(graph, rootCorner, distanceFromRoot);

        int highestDistance = distanceFromRoot.values().stream().max(Integer::compareTo).orElseThrow();

        int adjacentCorner = availableCorners.stream()
                .filter(node -> distanceFromRoot.get(node) != highestDistance).findFirst()
                .orElseThrow();

        int length = distanceFromRoot.get(adjacentCorner);

        // bfs from an adjacent corner
        Map<Integer, Integer> distanceFromAdjacent = new HashMap<>();
        bfs(graph, adjacentCorner, distanceFromAdjacent);

        Set<Integer> interestingNodes = new HashSet<>(Set.of(1, 2, 3, 2026));
        interestingNodes.addAll(corners);

        for (int interestingNode : interestingNodes) {
            if(!graph.containsKey(interestingNode)) continue; // test set does not have 2026 node
            int distanceToRoot = distanceFromRoot.get(interestingNode);
            int distanceToAdjacent = distanceFromAdjacent.get(interestingNode);

            int y = (distanceToRoot + distanceToAdjacent - length) / 2;
            int x = distanceToRoot - y;

            System.out.printf("Node %d -> (%d, %d)%n", interestingNode, x, y);
        }

        // see https://www.desmos.com/calculator/trip9ldmjt for final solution

        return -1;
    }

    void bfs(Map<Integer, Set<Integer>> graph, int root, Map<Integer, Integer> distances) {
        Set<Integer> adj = new HashSet<>(graph.get(root));

        distances.put(root, 0);

        Set<Integer> visited = new HashSet<>();
        visited.add(root);

        int distance = 1;
        while(!adj.isEmpty()) {
            Set<Integer> newAdj = new HashSet<>();
            visited.addAll(adj);

            for(int node : adj) {
                distances.put(node, distance);
                newAdj.addAll(graph.get(node));
            }

            adj.addAll(newAdj);
            adj.removeAll(visited);

            distance++;
        }
    }
}
