package com.cpt.adventofcode.solution.year2026.day3;

import com.cpt.adventofcode.annotations.AdventOfCodeSolution;
import com.cpt.adventofcode.solution.Solution;
import dev.christopping.tensor.Index;
import dev.christopping.tensor.Matrix;

import java.util.Set;
import java.util.stream.Stream;

@AdventOfCodeSolution(year = 2026, day = 3, part = 2,
        description = "Foggy Forest",
        link = "https://adventofcode.com/2026/day/3#part2"
)
public class Day3Part2Solution2026 implements Solution<Integer> {

    @Override
    public Integer solve(Stream<String> inputStream) {
        String[][] forest = inputStream.map(line -> line.split("")).toArray(String[][]::new);
        Set<Index> trees = Matrix.of(forest).filter(s -> s.equals("#")).sparseIndices();

        int squares = 0;

        for (Index first : trees) {
            for (Index second : trees) {
                long dx = second.get(0) - first.get(0);
                long dy = second.get(1) - first.get(1);

                if (dx <= 0 || dy < 0 || dy > first.get(0)) {
                    continue;
                }

                Index third = Index.of(first.get(0) - dy, first.get(1) + dx);
                Index fourth = Index.of(second.get(0) - dy, second.get(1) + dx);
                
                if (trees.contains(third) && trees.contains(fourth)) {
                    squares++;
                }
            }
        }

        return squares;
    }

}