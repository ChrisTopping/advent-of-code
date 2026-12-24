package com.cpt.adventofcode.solution.year2026.day4;

import com.cpt.adventofcode.annotations.AdventOfCodeSolution;
import com.cpt.adventofcode.solution.Solution;

import java.util.stream.Collectors;
import java.util.stream.Stream;

@AdventOfCodeSolution(year = 2026, day = 4, part = 2,
        description = "Perilous Pier",
        link = "https://adventofcode.com/2026/day/4#part2"
)
public class Day4Part2Solution2026 implements Solution<Integer> {

    @Override
    public Integer solve(Stream<String> inputStream) {
        String barcode = inputStream.collect(Collectors.joining(""));
        return BarcodeAnalyser.getShortestSequenceLength(barcode);
    }

}