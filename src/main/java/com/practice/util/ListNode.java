package com.practice.util;

/** Singly linked list node (LeetCode style) with helpers for building and printing. */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode(int val) { this.val = val; }
    public ListNode(int val, ListNode next) { this.val = val; this.next = next; }

    /** Build a list: ListNode.of(1, 2, 3) -> 1 -> 2 -> 3 */
    public static ListNode of(int... values) {
        ListNode dummy = new ListNode(0), cur = dummy;
        for (int v : values) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode cur = this;
        int guard = 0;
        while (cur != null && guard++ < 10_000) {
            sb.append(cur.val);
            if (cur.next != null) sb.append(" -> ");
            cur = cur.next;
        }
        if (cur != null) sb.append(" ... (cycle?)");
        return sb.toString();
    }
}
