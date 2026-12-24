package com.cpt.adventofcode.solution.year2026.day4;

import com.cpt.adventofcode.annotations.AdventOfCodeSolution;
import com.cpt.adventofcode.solution.Solution;

import java.util.stream.Stream;

@AdventOfCodeSolution(year = 2026, day = 4, part = 1,
        description = "Perilous Pier",
        link = "https://adventofcode.com/2026/day/4"
)
public class Day4Part1Solution2026 implements Solution<Integer> {

    @Override
    public Integer solve(Stream<String> inputStream) {
        return inputStream.mapToInt(BarcodeAnalyser::getShortestSequenceLength).sum();
    }

}