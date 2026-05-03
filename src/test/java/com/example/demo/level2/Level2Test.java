package com.example.demo.level2;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class Level2Test {

    @Test
    void filterEvens() {
        assertEquals(List.of(2, 4, 6), Level2.filterEvens(List.of(1, 2, 3, 4, 5, 6)));
        assertEquals(List.of(), Level2.filterEvens(List.of(1, 3, 5)));
    }

    @Test
    void sumList() {
        assertEquals(15, Level2.sumList(List.of(1, 2, 3, 4, 5)));
        assertEquals(0, Level2.sumList(List.of()));
    }

    @Test
    void sortAscending() {
        assertEquals(List.of(1, 2, 3, 4), Level2.sortAscending(List.of(3, 1, 4, 2)));
    }

    @Test
    void sortDescending() {
        assertEquals(List.of(4, 3, 2, 1), Level2.sortDescending(List.of(3, 1, 4, 2)));
    }

    @Test
    void removeDuplicates() {
        List<Integer> result = Level2.removeDuplicates(List.of(1, 2, 2, 3, 1));
        assertEquals(3, result.size());
        assertTrue(result.containsAll(List.of(1, 2, 3)));
    }

    @Test
    void intersection() {
        Set<Integer> a = Set.of(1, 2, 3);
        Set<Integer> b = Set.of(2, 3, 4);
        assertEquals(Set.of(2, 3), Level2.intersection(a, b));
    }

    @Test
    void union() {
        Set<Integer> a = Set.of(1, 2);
        Set<Integer> b = Set.of(2, 3);
        assertEquals(Set.of(1, 2, 3), Level2.union(a, b));
    }

    @Test
    void wordCount() {
        Map<String, Integer> result = Level2.wordCount(List.of("a", "b", "a", "c", "b", "a"));
        assertEquals(3, result.get("a"));
        assertEquals(2, result.get("b"));
        assertEquals(1, result.get("c"));
    }

    @Test
    void invertMap() {
        Map<String, Integer> original = Map.of("one", 1, "two", 2);
        Map<Integer, String> inverted = Level2.invertMap(original);
        assertEquals("one", inverted.get(1));
        assertEquals("two", inverted.get(2));
    }

    @Test
    void groupByFirstChar() {
        Map<Character, List<String>> result = Level2.groupByFirstChar(
                List.of("apple", "ant", "banana", "avocado"));
        assertEquals(3, result.get('a').size());
        assertEquals(1, result.get('b').size());
    }

    @Test
    void keyWithMaxValue() {
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 5);
        map.put("b", 12);
        map.put("c", 3);
        assertEquals("b", Level2.keyWithMaxValue(map));
    }
}
