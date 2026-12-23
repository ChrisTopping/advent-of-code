package com.cpt.adventofcode.solution.year2026.day1;

import com.cpt.adventofcode.annotations.AdventOfCodeSolution;
import com.cpt.adventofcode.solution.Solution;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@AdventOfCodeSolution(year = 2026, day = 1, part = 1,
        description = "Dusty Shed",
        link = "https://adventofcode.com/2026/day/1"
)
public class Day1Part1Solution2026 implements Solution<Long> {

    @Override
    public Long solve(Stream<String> inputStream) {
        return inputStream.map(Integer::parseInt)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(Math::multiplyExact)
                .orElse(0);
    }

}