package com.cpt.adventofcode.solution.year2026.day2;

import com.cpt.adventofcode.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Day 2 Part 1")
class Day2Part1Solution2026Test extends BaseTest<Integer> {

    @Test
    @DisplayName("Given test input: should return 16")
    void givenTestInput_ShouldReturn16() {
        Day2Part1Solution2026 solution = new Day2Part1Solution2026();
        assertSolutionIsCorrect(solution, 16);
    }

}