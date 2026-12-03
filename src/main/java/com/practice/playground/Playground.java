package com.practice.playground;

import com.practice.util.ListNode;
import com.practice.util.Printer;
import com.practice.util.TreeNode;

import java.util.*;
import java.util.stream.*;

/**
 * Scratch pad: write any code in main() and run/debug it directly.
 * IDE: click the green ▶ / 🐞 next to main().
 * CLI: ./gradlew runMain        (or add -Pdebug to attach a debugger on port 5005)
 */
public class Playground {

    public static void main(String[] args) {
        int[] nums = {5, 2, 8, 1, 9};
        Arrays.sort(nums);
        Printer.print(nums);

        ListNode list = ListNode.of(1, 2, 3, 4);
        System.out.println("List: " + list);

        TreeNode tree = TreeNode.of(3, 9, 20, null, null, 15, 7);
        System.out.println("Tree: " + tree);

        Map<Character, Long> freq = "interview".chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, TreeMap::new, Collectors.counting()));
        System.out.println("Char frequency: " + freq);
    }
}
