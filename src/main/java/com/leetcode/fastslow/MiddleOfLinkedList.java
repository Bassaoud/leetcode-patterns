package com.leetcode.fastslow;

import com.leetcode.common.ListNode;

/**
 * LeetCode 876 — Middle of the Linked List
 * https://leetcode.com/problems/middle-of-the-linked-list/
 *
 * Pattern : Fast & Slow Pointers
 * Complexite : O(n) temps, O(1) espace
 */
public class MiddleOfLinkedList {
    public ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
