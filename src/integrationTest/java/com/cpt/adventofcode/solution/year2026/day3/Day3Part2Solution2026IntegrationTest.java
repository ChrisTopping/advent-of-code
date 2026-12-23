package com.cpt.adventofcode.solution.year2026.day3;

import com.cpt.adventofcode.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Day 3 Part 2")
class Day3Part2Solution2026IntegrationTest extends BaseTest<Integer> {

    @Test
    @DisplayName("Given test input: should return 1548")
    void givenTestInput_ShouldReturn1548() {
        Day3Part2Solution2026 solution = new Day3Part2Solution2026();
        assertSolutionIsCorrect(solution, 1548);
    }

}