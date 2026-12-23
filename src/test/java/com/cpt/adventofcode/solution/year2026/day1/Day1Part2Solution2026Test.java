package com.cpt.adventofcode.solution.year2026.day1;

import com.cpt.adventofcode.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Day 1 Part 2")
class Day1Part2Solution2026Test extends BaseTest<Long> {

    @Test
    @DisplayName("Given test input: should return 193050L")
    void givenTestInput_ShouldReturn193050L() {
        Day1Part2Solution2026 solution = new Day1Part2Solution2026();
        assertSolutionIsCorrect(solution, 193050L);
    }

}