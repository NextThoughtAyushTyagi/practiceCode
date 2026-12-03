package com.practice.problems.arrays;

import com.practice.util.Printer;

import java.util.HashMap;
import java.util.Map;

/**
 * Two Sum: return indices of the two numbers that add up to target.
 * Time O(n), Space O(n).
 */
public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) {
                return new int[]{seen.get(need), i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        TwoSum s = new TwoSum();
        Printer.check("basic", new int[]{0, 1}, s.twoSum(new int[]{2, 7, 11, 15}, 9));
        Printer.check("middle", new int[]{1, 2}, s.twoSum(new int[]{3, 2, 4}, 6));
        Printer.check("none", new int[0], s.twoSum(new int[]{1, 2}, 10));
    }
}
