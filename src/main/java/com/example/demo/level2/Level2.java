package com.example.demo.level2;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Level 2 – Collections & Maps
 * Topics: List, Set, Map, iteration, sorting, grouping
 */
public class Level2 {

    // ── Task 1: List operations ───────────────────────────────────────────────

    /** Returns a new list containing only the even numbers from the input. */
    public static List<Integer> filterEvens(List<Integer> numbers) {
        List<Integer> result = new ArrayList<>();
        for (int n : numbers) {
            if (n % 2 == 0) result.add(n);
        }
        return result;
    }

    /** Returns the sum of all integers in the list. */
    public static int sumList(List<Integer> numbers) {
        int sum = 0;
        for (int n : numbers) sum += n;
        return sum;
    }

    /** Returns the list sorted in ascending order (does not mutate the input). */
    public static List<Integer> sortAscending(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        return copy;
    }

    /** Returns the list sorted in descending order. */
    public static List<Integer> sortDescending(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        copy.sort(Collections.reverseOrder());
        return copy;
    }

    /** Removes duplicate values from a list while preserving order. */
    public static List<Integer> removeDuplicates(List<Integer> numbers) {
        return new ArrayList<>(new LinkedHashSet<>(numbers));
    }

    // ── Task 2: Set operations ────────────────────────────────────────────────

    /** Returns the intersection of two sets. */
    public static <T> Set<T> intersection(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }

    /** Returns the union of two sets. */
    public static <T> Set<T> union(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }

    // ── Task 3: Map operations ────────────────────────────────────────────────

    /**
     * Given a list of words, returns a map where each key is a word
     * and the value is how many times it appears in the list.
     */
    public static Map<String, Integer> wordCount(List<String> words) {
        Map<String, Integer> counts = new HashMap<>();
        for (String word : words) {
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }
        return counts;
    }

    /**
     * Inverts a map: keys become values and values become keys.
     * Assumes values are unique.
     */
    public static <K, V> Map<V, K> invertMap(Map<K, V> original) {
        Map<V, K> inverted = new HashMap<>();
        for (Map.Entry<K, V> entry : original.entrySet()) {
            inverted.put(entry.getValue(), entry.getKey());
        }
        return inverted;
    }

    /**
     * Groups a list of strings by their first character.
     * E.g. ["apple","ant","banana"] → {'a': ["apple","ant"], 'b': ["banana"]}
     */
    public static Map<Character, List<String>> groupByFirstChar(List<String> words) {
        Map<Character, List<String>> result = new LinkedHashMap<>();
        for (String word : words) {
            if (word == null || word.isEmpty()) continue;
            char key = word.charAt(0);
            result.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        return result;
    }

    /** Returns the key with the highest integer value in the map. */
    public static String keyWithMaxValue(Map<String, Integer> map) {
        return map.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }
}
