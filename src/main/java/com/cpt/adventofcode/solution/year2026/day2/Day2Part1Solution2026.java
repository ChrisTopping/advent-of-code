package com.cpt.adventofcode.solution.year2026.day2;

import com.cpt.adventofcode.annotations.AdventOfCodeSolution;
import com.cpt.adventofcode.solution.Solution;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

@AdventOfCodeSolution(year = 2026, day = 2, part = 1,
        description = "Fulminating Farmland",
        link = "https://adventofcode.com/2026/day/2"
)
public class Day2Part1Solution2026 implements Solution<Integer> {

    private static final String SEQUENCE = "roygbv";
    
    @Override
    public Integer solve(Stream<String> inputStream) {
        int distance = 0;
        int current = 0;
        
        List<String> instructions = Arrays.stream(inputStream.toList().getFirst().split("")).toList();

        for (String instruction : instructions) {
            int next = SEQUENCE.indexOf(instruction);
            int i = (next - current) %  6;
            if (i >= 1) {
                distance += i;
            } else {
                distance += 6 + i;
            }
            current = next;
        }

        return distance;
    }

}