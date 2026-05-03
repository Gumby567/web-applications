package com.example.demo.level3;

import org.junit.jupiter.api.Test;
import java.util.*;
import java.util.function.*;
import static org.junit.jupiter.api.Assertions.*;

class Level3Test {

    @Test
    void filterEvens() {
        assertEquals(List.of(2, 4), Level3.filterEvens(List.of(1, 2, 3, 4, 5)));
    }

    @Test
    void doubleAll() {
        assertEquals(List.of(2, 4, 6), Level3.doubleAll(List.of(1, 2, 3)));
    }

    @Test
    void sumReduce() {
        assertEquals(10, Level3.sumReduce(List.of(1, 2, 3, 4)));
        assertEquals(0, Level3.sumReduce(List.of()));
    }

    @Test
    void findMax() {
        assertEquals(9, Level3.findMax(List.of(3, 9, 1, 7)).getAsInt());
        assertTrue(Level3.findMax(List.of()).isEmpty());
    }

    @Test
    void countGreaterThan() {
        assertEquals(3, Level3.countGreaterThan(List.of(1, 5, 8, 3, 10), 4));
    }

    @Test
    void toUpperCase() {
        assertEquals(List.of("HELLO", "WORLD"), Level3.toUpperCase(List.of("hello", "world")));
    }

    @Test
    void startingWith() {
        assertEquals(List.of("apple", "avocado"),
                Level3.startingWith(List.of("apple", "banana", "avocado"), "a"));
    }

    @Test
    void joinWith() {
        assertEquals("a,b,c", Level3.joinWith(List.of("a", "b", "c"), ","));
    }

    @Test
    void sortedDistinct() {
        assertEquals(List.of("apple", "banana", "cherry"),
                Level3.sortedDistinct(List.of("banana", "apple", "banana", "cherry")));
    }

    @Test
    void groupByLength() {
        Map<Integer, List<String>> result = Level3.groupByLength(List.of("hi", "hey", "ok", "hello"));
        assertEquals(2, result.get(2).size());
        assertEquals(1, result.get(5).size());
    }

    @Test
    void partitionEvenOdd() {
        Map<Boolean, List<Integer>> result = Level3.partitionEvenOdd(List.of(1, 2, 3, 4, 5));
        assertEquals(List.of(2, 4), result.get(true));
        assertEquals(List.of(1, 3, 5), result.get(false));
    }

    @Test
    void wordLengthMap() {
        Map<String, Integer> result = Level3.wordLengthMap(List.of("hi", "hello", "hey"));
        assertEquals(2, result.get("hi"));
        assertEquals(5, result.get("hello"));
    }

    @Test
    void applyToAll() {
        List<String> result = Level3.applyToAll(List.of(1, 2, 3), Object::toString);
        assertEquals(List.of("1", "2", "3"), result);
    }

    @Test
    void hasLength() {
        Predicate<String> p = Level3.hasLength(3);
        assertTrue(p.test("abc"));
        assertFalse(p.test("ab"));
    }

    @Test
    void compose() {
        Function<Integer, Integer> times2 = x -> x * 2;
        Function<Integer, String> toStr = Object::toString;
        Function<Integer, String> composed = Level3.compose(times2, toStr);
        assertEquals("10", composed.apply(5));
    }

    @Test
    void findFirst() {
        Optional<Integer> result = Level3.findFirst(List.of(1, 3, 4, 6), n -> n % 2 == 0);
        assertEquals(4, result.get());
    }

    @Test
    void getOrDefault() {
        assertEquals("fallback", Level3.getOrDefault(Optional.empty(), "fallback"));
        assertEquals("value", Level3.getOrDefault(Optional.of("value"), "fallback"));
    }

    @Test
    void sortByLengthThenAlpha() {
        List<String> sorted = Level3.sortByLengthThenAlpha(List.of("banana", "hi", "ok", "apple", "cat"));
        assertEquals(List.of("hi", "ok", "cat", "apple", "banana"), sorted);
    }

    @Test
    void topN() {
        assertEquals(List.of(9, 7, 5), Level3.topN(List.of(3, 9, 1, 7, 5), 3));
    }
}
