package com.leetcode.fastslow;

import com.leetcode.common.ListNode;

/**
 * LeetCode 141 — Linked List Cycle
 * https://leetcode.com/problems/linked-list-cycle/
 *
 * Pattern : Fast & Slow Pointers (Floyd's Cycle Detection)
 * Complexite : O(n) temps, O(1) espace
 */
public class LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
}
