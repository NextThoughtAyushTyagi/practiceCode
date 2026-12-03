package com.practice.problems.arrays;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/** Plain JUnit 5 test (no Spring context) — fast to run and debug. */
class TwoSumTest {

    private final TwoSum solution = new TwoSum();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{2, 7, 11, 15}, 9, new int[]{0, 1}),
                Arguments.of(new int[]{3, 2, 4}, 6, new int[]{1, 2}),
                Arguments.of(new int[]{3, 3}, 6, new int[]{0, 1})
        );
    }

    @ParameterizedTest(name = "{index}: target={1}")
    @MethodSource("cases")
    void findsPair(int[] nums, int target, int[] expected) {
        assertThat(solution.twoSum(nums, target)).containsExactly(expected);
    }
}
