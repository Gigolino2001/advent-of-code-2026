package aoc.day01;

import aoc.Inputs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day01 {


    public static HashMap<Integer,Long> buildFrequency(List<String> input) {
        HashMap<Integer, Long> frequency = new HashMap<>();
        for (String line : input) {
            int key = Integer.parseInt(line);
            frequency.put(key, frequency.getOrDefault(key, 0L) + 1);
        }
        return frequency;
    }

    public static List<Integer> topK (HashMap<Integer, Long> frequency, final int k, final boolean ascending) {

        return frequency.entrySet()
                        .stream()
                        .sorted(ascending ? Map.Entry.comparingByValue() : Map.Entry.<Integer, Long>comparingByValue().reversed())
                        .limit(k)
                        .map(Map.Entry::getKey)
                        .collect(Collectors.toCollection(ArrayList::new));
    }

    public static long part1(List<String> input) {
        HashMap<Integer, Long> frequency = buildFrequency(input);
        List<Integer> topK = topK(frequency, 3 ,false);


        return topK.stream().reduce(1, (a, b) -> a * b);
    }

    public static long part2(List<String> input) {
        HashMap<Integer, Long> frequency = buildFrequency(input);
        List<Integer> topK = topK(frequency, 3 ,true);


        return topK.stream().reduce(1, (a, b) -> a * b);
    }

    public static void main(String[] args) {
        List<String> input = Inputs.lines(1, "input.txt");
        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }
}
