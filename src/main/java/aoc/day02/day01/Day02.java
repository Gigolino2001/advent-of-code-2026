package aoc.day02.day01;

import aoc.Inputs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day02
{

    private static Map<Character, Integer> sequence = Map.of(
            'r', 0,
            'o', 1,
            'y', 2,
            'g', 3,
            'b', 4,
            'v', 5
    );

    public static long part1(final Character[] input) {
        char current = 'r';
        int totalDistance = 0;
        for (char desired : input) {
            if (current == desired) {
                totalDistance += sequence.size();
            }
            else if (sequence.get(current) < sequence.get(desired)) {
                totalDistance += sequence.get(desired) - sequence.get(current);
            }
            else {
                totalDistance += sequence.size()  - sequence.get(current) + sequence.get(desired);
            }
            current = desired;
        }

        return totalDistance;
    }

    // Incorrect -> Couldn't find a easy solution for this one
    public static long part2(Character[] input) {
        Arrays.sort(input, Comparator.comparingInt(sequence::get));

        return part1(input);
    }

    public static void main(String[] args) {
        Character[] input = Inputs.chars(2, "input.txt");
        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }
}
