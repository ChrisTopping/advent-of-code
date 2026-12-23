package com.cpt.adventofcode.solution.year2026.day3;

import com.cpt.adventofcode.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Day 3 Part 2")
class Day3Part2Solution2026Test extends BaseTest<Integer> {

    @Test
    @DisplayName("Given test input: should return 5")
    void givenTestInput_ShouldReturn5() {
        Day3Part2Solution2026 solution = new Day3Part2Solution2026();
        assertSolutionIsCorrect(solution, 5);
    }

}