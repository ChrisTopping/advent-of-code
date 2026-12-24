package com.cpt.adventofcode.solution.year2026.day4;

import com.cpt.adventofcode.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Day 4 Part 2")
class Day4Part2Solution2026IntegrationTest extends BaseTest<Integer> {

    @Test
    @DisplayName("Given test input: should return 1749")
    void givenTestInput_ShouldReturn1749() {
        Day4Part2Solution2026 solution = new Day4Part2Solution2026();
        assertSolutionIsCorrect(solution, 1749);
    }

}