package com.cpt.adventofcode.solution.year2026.day3;

import com.cpt.adventofcode.annotations.AdventOfCodeSolution;
import com.cpt.adventofcode.solution.Solution;
import dev.christopping.tensor.Index;
import dev.christopping.tensor.Matrix;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@AdventOfCodeSolution(year = 2026, day = 3, part = 1,
        description = "Foggy Forest",
        link = "https://adventofcode.com/2026/day/3"
)
public class Day3Part1Solution2026 implements Solution<Integer> {

    @Override
    public Integer solve(Stream<String> inputStream) {
        String[][] forest = inputStream.map(line -> line.split("")).toArray(String[][]::new);
        Set<Index> trees = Matrix.of(forest).filter(s -> s.equals("#")).sparseIndices();

        int squares = 0;
        
        Map<Long, List<Index>> rows = trees.stream()
                .collect(Collectors.groupingBy(index -> index.get(1)));

        for (List<Index> row : rows.values()) {
            for (Index first : row) {
                for (Index second : row) {
                    long size = second.get(0) - first.get(0);
                    if (size <= 0) {
                        continue;
                    }

                    Index third = Index.of(first.get(0), first.get(1) + size);
                    Index fourth = Index.of(second.get(0), second.get(1) + size);

                    if (trees.contains(third) && trees.contains(fourth)) {
                        squares++;
                    }
                }
            }
        }

        return squares;
    }

}