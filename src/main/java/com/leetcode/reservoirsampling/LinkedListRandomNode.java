package com.leetcode.reservoirsampling;

import com.leetcode.common.ListNode;

import java.util.Random;

/**
 * LeetCode 382 — Linked List Random Node
 * https://leetcode.com/problems/linked-list-random-node/
 *
 * Pattern : Reservoir Sampling (k=1)
 * Complexite : O(n) temps, O(1) espace par getRandom
 */
public class LinkedListRandomNode {
    private ListNode head;
    private Random rand;

    public LinkedListRandomNode(ListNode head) {
        this.head = head;
        this.rand = new Random();
    }

    public int getRandom() {
        int result = head.val;
        ListNode curr = head.next;
        int i = 2;
        while (curr != null) {
            if (rand.nextInt(i) == 0) result = curr.val;
            curr = curr.next;
            i++;
        }
        return result;
    }
}
