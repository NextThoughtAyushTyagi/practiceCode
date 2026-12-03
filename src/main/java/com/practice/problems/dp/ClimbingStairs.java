package com.practice.problems.dp;

import com.practice.util.Printer;

/** Climbing Stairs: ways to climb n steps taking 1 or 2 at a time. O(n) time, O(1) space. */
public class ClimbingStairs {

    public int climbStairs(int n) {
        int a = 1, b = 1;
        for (int i = 2; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    public static void main(String[] args) {
        ClimbingStairs s = new ClimbingStairs();
        Printer.check("n=2", 2, s.climbStairs(2));
        Printer.check("n=5", 8, s.climbStairs(5));
    }
}
