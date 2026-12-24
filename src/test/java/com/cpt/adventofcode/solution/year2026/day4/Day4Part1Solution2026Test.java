package com.cpt.adventofcode.solution.year2026.day4;

import com.cpt.adventofcode.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Day 4 Part 1")
class Day4Part1Solution2026Test extends BaseTest<Integer> {

    @Test
    @DisplayName("Given test input: should return 16")
    void givenTestInput_ShouldReturn16() {
        Day4Part1Solution2026 solution = new Day4Part1Solution2026();
        assertSolutionIsCorrect(solution, 16);
    }

}