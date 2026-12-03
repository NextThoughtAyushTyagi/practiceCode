package com.practice.problems.linkedlist;

import com.practice.util.ListNode;

/** Reverse a singly linked list iteratively. O(n) time, O(1) space. */
public class ReverseLinkedList {

    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }

    public static void main(String[] args) {
        System.out.println(new ReverseLinkedList().reverse(ListNode.of(1, 2, 3, 4, 5)));
    }
}
