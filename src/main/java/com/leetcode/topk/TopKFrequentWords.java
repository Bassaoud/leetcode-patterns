package com.leetcode.topk;

import java.util.*;

/**
 * LeetCode 692 — Top K Frequent Words
 * https://leetcode.com/problems/top-k-frequent-words/
 *
 * Pattern : Top K Elements (Min-Heap + lexicographic order)
 * Complexite : O(n log k) temps, O(n) espace
 */
public class TopKFrequentWords {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) freq.put(w, freq.getOrDefault(w, 0) + 1);

        PriorityQueue<String> minHeap = new PriorityQueue<>(
            (a, b) -> freq.get(a).equals(freq.get(b)) ? b.compareTo(a) : freq.get(a) - freq.get(b)
        );
        for (String word : freq.keySet()) {
            minHeap.offer(word);
            if (minHeap.size() > k) minHeap.poll();
        }

        List<String> result = new ArrayList<>();
        while (!minHeap.isEmpty()) result.add(minHeap.poll());
        Collections.reverse(result);
        return result;
    }
}
