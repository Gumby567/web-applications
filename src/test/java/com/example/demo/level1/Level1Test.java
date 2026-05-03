package com.example.demo.level1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Level1Test {

    @Test
    void personConstructorAndGetters() {
        Level1.Person p = new Level1.Person("Alice", 30);
        assertEquals("Alice", p.getName());
        assertEquals(30, p.getAge());
    }

    @Test
    void personSetters() {
        Level1.Person p = new Level1.Person("Bob", 20);
        p.setName("Charlie");
        p.setAge(25);
        assertEquals("Charlie", p.getName());
        assertEquals(25, p.getAge());
    }

    @Test
    void personToString() {
        Level1.Person p = new Level1.Person("Diana", 22);
        assertTrue(p.toString().contains("Diana"));
        assertTrue(p.toString().contains("22"));
    }

    @Test
    void personEquality() {
        Level1.Person a = new Level1.Person("Eve", 28);
        Level1.Person b = new Level1.Person("Eve", 28);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void personInequality() {
        Level1.Person a = new Level1.Person("Eve", 28);
        Level1.Person b = new Level1.Person("Eve", 29);
        assertNotEquals(a, b);
    }

    @Test
    void add() {
        assertEquals(5, Level1.add(2, 3));
        assertEquals(0, Level1.add(-1, 1));
    }

    @Test
    void isEven() {
        assertTrue(Level1.isEven(4));
        assertFalse(Level1.isEven(7));
        assertTrue(Level1.isEven(0));
    }

    @Test
    void max() {
        assertEquals(9, Level1.max(4, 9));
        assertEquals(5, Level1.max(5, 5));
    }

    @Test
    void reverse() {
        assertEquals("olleh", Level1.reverse("hello"));
        assertEquals("a", Level1.reverse("a"));
    }

    @Test
    void isPalindrome() {
        assertTrue(Level1.isPalindrome("racecar"));
        assertTrue(Level1.isPalindrome("A man a plan a canal Panama"));
        assertFalse(Level1.isPalindrome("hello"));
    }

    @Test
    void dogSpeaks() {
        Level1.Dog dog = new Level1.Dog("Rex");
        assertTrue(dog.speak().contains("Woof"));
        assertEquals("Dog", dog.getSpecies());
    }

    @Test
    void catSpeaks() {
        Level1.Cat cat = new Level1.Cat("Whiskers");
        assertTrue(cat.speak().contains("Meow"));
        assertEquals("Cat", cat.getSpecies());
    }
}
