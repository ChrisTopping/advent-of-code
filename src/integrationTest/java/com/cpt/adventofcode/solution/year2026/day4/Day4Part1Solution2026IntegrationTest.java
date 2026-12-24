package com.cpt.adventofcode.solution.year2026.day4;

import com.cpt.adventofcode.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Day 4 Part 1")
class Day4Part1Solution2026IntegrationTest extends BaseTest<Integer> {

    @Test
    @DisplayName("Given test input: should return 7862")
    void givenTestInput_ShouldReturn7862() {
        Day4Part1Solution2026 solution = new Day4Part1Solution2026();
        assertSolutionIsCorrect(solution, 7862);
    }

}