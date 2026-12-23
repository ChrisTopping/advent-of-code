package com.cpt.adventofcode.solution.year2026.day1;

import com.cpt.adventofcode.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Day 1 Part 1")
class Day1Part1Solution2026IntegrationTest extends BaseTest<Long> {

    @Test
    @DisplayName("Given test input: should return 294403265L")
    void givenTestInput_ShouldReturn294403265L() {
        Day1Part1Solution2026 solution = new Day1Part1Solution2026();
        assertSolutionIsCorrect(solution, 294403265L);
    }

}