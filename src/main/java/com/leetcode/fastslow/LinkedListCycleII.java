package com.leetcode.fastslow;

import com.leetcode.common.ListNode;

/**
 * LeetCode 142 — Linked List Cycle II
 * https://leetcode.com/problems/linked-list-cycle-ii/
 *
 * Pattern : Fast & Slow Pointers
 * Complexite : O(n) temps, O(1) espace
 */
public class LinkedListCycleII {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head, fast = head;
        boolean hasCycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                hasCycle = true;
                break;
            }
        }
        if (!hasCycle) return null;
        // Find the start of the cycle
        slow = head;
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }
}
