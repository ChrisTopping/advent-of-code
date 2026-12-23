package com.cpt.adventofcode.solution.year2026.day1;

import com.cpt.adventofcode.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Day 1 Part 1")
class Day1Part1Solution2026Test extends BaseTest<Long> {

    @Test
    @DisplayName("Given test input: should return 186276L")
    void givenTestInput_ShouldReturn186276L() {
        Day1Part1Solution2026 solution = new Day1Part1Solution2026();
        assertSolutionIsCorrect(solution, 186276L);
    }

}