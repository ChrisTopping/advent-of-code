package com.cpt.adventofcode.solution.year2026.day3;

import com.cpt.adventofcode.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Day 3 Part 1")
class Day3Part1Solution2026IntegrationTest extends BaseTest<Integer> {

    @Test
    @DisplayName("Given test input: should return 336")
    void givenTestInput_ShouldReturn336() {
        Day3Part1Solution2026 solution = new Day3Part1Solution2026();
        assertSolutionIsCorrect(solution, 336);
    }

}