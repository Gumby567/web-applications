package com.example.demo.level3;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Level 3 – Streams & Functional Programming
 * Topics: Stream API, lambda expressions, method references, Optional,
 *         filter/map/reduce, collectors, Comparator, Function composition
 */
public class Level3 {

    // ── Task 1: Basic Stream operations ──────────────────────────────────────

    /** Returns only the even numbers from the list using streams. */
    public static List<Integer> filterEvens(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
    }

    /** Returns each number multiplied by 2. */
    public static List<Integer> doubleAll(List<Integer> numbers) {
        return numbers.stream()
                .map(n -> n * 2)
                .collect(Collectors.toList());
    }

    /** Returns the sum of all numbers using reduce. */
    public static int sumReduce(List<Integer> numbers) {
        return numbers.stream()
                .reduce(0, Integer::sum);
    }

    /** Returns the maximum value wrapped in Optional. */
    public static OptionalInt findMax(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .max();
    }

    /** Returns the count of elements greater than the given threshold. */
    public static long countGreaterThan(List<Integer> numbers, int threshold) {
        return numbers.stream()
                .filter(n -> n > threshold)
                .count();
    }

    // ── Task 2: String streams ────────────────────────────────────────────────

    /** Converts all strings to upper case. */
    public static List<String> toUpperCase(List<String> words) {
        return words.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
    }

    /** Returns only strings that start with the given prefix. */
    public static List<String> startingWith(List<String> words, String prefix) {
        return words.stream()
                .filter(w -> w.startsWith(prefix))
                .collect(Collectors.toList());
    }

    /** Joins all strings with the given delimiter. */
    public static String joinWith(List<String> words, String delimiter) {
        return String.join(delimiter, words);
    }

    /** Returns a sorted list of distinct strings. */
    public static List<String> sortedDistinct(List<String> words) {
        return words.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    // ── Task 3: Collectors ────────────────────────────────────────────────────

    /**
     * Groups a list of strings by their length.
     * E.g. ["hi","hey","ok","hello"] → {2: ["hi","ok"], 3: ["hey"], 5: ["hello"]}
     */
    public static Map<Integer, List<String>> groupByLength(List<String> words) {
        return words.stream()
                .collect(Collectors.groupingBy(String::length));
    }

    /** Partitions numbers into two groups: even (true) and odd (false). */
    public static Map<Boolean, List<Integer>> partitionEvenOdd(List<Integer> numbers) {
        return numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
    }

    /** Returns a map: word → length of word. */
    public static Map<String, Integer> wordLengthMap(List<String> words) {
        return words.stream()
                .collect(Collectors.toMap(
                        Function.identity(),
                        String::length,
                        (existing, replacement) -> existing   // handle duplicates
                ));
    }

    // ── Task 4: Functions & lambdas ───────────────────────────────────────────

    /**
     * Applies the given function to every element in the list
     * and returns the resulting list.
     */
    public static <T, R> List<R> applyToAll(List<T> list, Function<T, R> fn) {
        return list.stream().map(fn).collect(Collectors.toList());
    }

    /**
     * Returns a Predicate that checks whether a string has exactly the
     * given length.
     */
    public static Predicate<String> hasLength(int length) {
        return s -> s.length() == length;
    }

    /**
     * Composes two functions: first applies f, then applies g.
     */
    public static <A, B, C> Function<A, C> compose(Function<A, B> f, Function<B, C> g) {
        return f.andThen(g);
    }

    // ── Task 5: Optional ─────────────────────────────────────────────────────

    /**
     * Returns the first element of the list that satisfies the predicate,
     * wrapped in Optional.
     */
    public static <T> Optional<T> findFirst(List<T> list, Predicate<T> predicate) {
        return list.stream().filter(predicate).findFirst();
    }

    /**
     * Returns the value if present, otherwise returns the fallback.
     */
    public static <T> T getOrDefault(Optional<T> optional, T fallback) {
        return optional.orElse(fallback);
    }

    // ── Task 6: Comparators ───────────────────────────────────────────────────

    /**
     * Sorts a list of strings first by length (ascending),
     * then alphabetically for equal lengths.
     */
    public static List<String> sortByLengthThenAlpha(List<String> words) {
        return words.stream()
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .collect(Collectors.toList());
    }

    /**
     * Returns the top-N largest integers from the list.
     */
    public static List<Integer> topN(List<Integer> numbers, int n) {
        return numbers.stream()
                .sorted(Comparator.reverseOrder())
                .limit(n)
                .collect(Collectors.toList());
    }
}
