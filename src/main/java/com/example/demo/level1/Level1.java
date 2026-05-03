package com.example.demo.level1;

import java.util.Objects;

/**
 * Level 1 – Objects & Functions
 * Topics: class creation, constructors, getters/setters, toString, equals/hashCode, static methods
 */
public class Level1 {

    // ── Task 1: Create a simple Person class ──────────────────────────────────

    public static class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }

        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Person other)) return false;
            return age == other.age && Objects.equals(name, other.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, age);
        }
    }

    // ── Task 2: Static utility functions ─────────────────────────────────────

    /** Returns the sum of two integers. */
    public static int add(int a, int b) {
        return a + b;
    }

    /** Returns true if the number is even. */
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    /** Returns the larger of two integers. */
    public static int max(int a, int b) {
        return a >= b ? a : b;
    }

    /** Reverses a string. */
    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    /** Returns true if the string is a palindrome (case-insensitive). */
    public static boolean isPalindrome(String s) {
        String clean = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        return clean.equals(new StringBuilder(clean).reverse().toString());
    }

    // ── Task 3: Simple inheritance ────────────────────────────────────────────

    public static class Animal {
        private final String species;

        public Animal(String species) {
            this.species = species;
        }

        public String getSpecies() { return species; }

        public String speak() {
            return "...";
        }
    }

    public static class Dog extends Animal {
        private final String name;

        public Dog(String name) {
            super("Dog");
            this.name = name;
        }

        public String getName() { return name; }

        @Override
        public String speak() {
            return name + " says: Woof!";
        }
    }

    public static class Cat extends Animal {
        private final String name;

        public Cat(String name) {
            super("Cat");
            this.name = name;
        }

        public String getName() { return name; }

        @Override
        public String speak() {
            return name + " says: Meow!";
        }
    }
}
