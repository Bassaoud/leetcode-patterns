package com.leetcode.linkedlistreversal;

import com.leetcode.common.ListNode;

/**
 * LeetCode 206 — Reverse Linked List
 * https://leetcode.com/problems/reverse-linked-list/
 *
 * Pattern : In-place Reversal of a LinkedList
 * Complexite : O(n) temps, O(1) espace
 */
public class ReverseLinkedList {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null, curr = head;
        while (curr != null) {
            ListNode nextTmp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTmp;
        }
        return prev;
    }
}
