package com.leetcode.fastslow;

import com.leetcode.common.ListNode;

/**
 * LeetCode 234 — Palindrome Linked List
 * https://leetcode.com/problems/palindrome-linked-list/
 *
 * Pattern : Fast & Slow Pointers + In-place Reversal
 * Complexite : O(n) temps, O(1) espace
 */
public class PalindromeLinkedList {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;

        // Find middle
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        ListNode prev = null;
        while (slow != null) {
            ListNode next = slow.next;
            slow.next = prev;
            prev = slow;
            slow = next;
        }

        // Compare both halves
        ListNode left = head, right = prev;
        while (right != null) {
            if (left.val != right.val) return false;
            left = left.next;
            right = right.next;
        }
        return true;
    }
}
