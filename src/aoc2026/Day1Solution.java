package aoc2026;

import common.Solution;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class Day1Solution implements Solution {

    @Override
    public Object part1(List<String> dataset) {
        int numberOfMaxValues = 3;
        Map<String, Integer> counts = new HashMap<>();
        dataset.forEach(line -> {
            if (!counts.containsKey(line)) {
                counts.put(line, 1);
            } else {
                counts.put(line, counts.get(line) + 1);
            }
        });
        List<Integer> solutions = new ArrayList<>();
        for (int i = 0; i < numberOfMaxValues; i++) {
            String max = findMaxCount(counts);
            solutions.add((Integer.parseInt(max)));
            counts.remove(max);
        }
        return solutions.stream().reduce(1, (a, b) -> a * b);
    }

    @Override
    public Object part2(List<String> dataset) {
        int numberOfMaxValues = 3;
        Map<String, Integer> counts = new HashMap<>();
        dataset.forEach(line -> {
            if (!counts.containsKey(line)) {
                counts.put(line, 1);
            } else {
                counts.put(line, counts.get(line) + 1);
            }
        });
        List<Integer> solutions = new ArrayList<>();
        for (int i = 0; i < numberOfMaxValues; i++) {
            String max = findMinCount(counts);
            solutions.add((Integer.parseInt(max)));
            counts.remove(max);
        }
        return solutions.stream().reduce(1, (a, b) -> a * b);
    }

    private String findMaxCount(Map<String, Integer> input) {
        AtomicInteger max = new AtomicInteger();
        AtomicReference<String> keyMax = new AtomicReference<>();
        input.forEach((key, value) -> {
            if (value > max.get()) {
                max.set(value);
                keyMax.set(key);
            }
        });
        return keyMax.get();
    }

    private String findMinCount(Map<String, Integer> input) {
        String minKey = null;
        int minValue = Integer.MAX_VALUE;

        for (Map.Entry<String, Integer> entry : input.entrySet()) {
            if (entry.getValue() < minValue && !entry.getKey().isEmpty()) {
                minValue = entry.getValue();
                minKey = entry.getKey();
            }
        }

        return minKey;
    }
}
