package com.cpt.adventofcode.solution.year2026.day2;

import com.cpt.adventofcode.annotations.AdventOfCodeSolution;
import com.cpt.adventofcode.solution.Solution;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@AdventOfCodeSolution(year = 2026, day = 2, part = 2,
        description = "Fulminating Farmland",
        link = "https://adventofcode.com/2026/day/2#part2"
)
public class Day2Part2Solution2026 implements Solution<Integer> {

    private static final String SEQUENCE = "roygbv";

    @Override
    public Integer solve(Stream<String> inputStream) {
        String input = inputStream.collect(Collectors.joining(""));
        long cycles = input.length();
        
        int sequenceLength = SEQUENCE.length();

        Integer lastIndex = Arrays.stream(SEQUENCE.substring(1).split(""))
                .filter(input::contains)
                .findFirst()
                .map(SEQUENCE::indexOf)
                .orElse(sequenceLength);
        
        return Math.toIntExact(sequenceLength * (cycles - 1) + lastIndex);
    }

}