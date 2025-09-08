package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class FactorizerTest {

    @Test
    void TestOf245() {
        int[] expected = {5, 7, 7};
        int[] actual = Factorizer.getPrime(245);

        assertArrayEquals(expected, actual, "Prime factors of 245 are 5, 7, 7");
    }

    @Test
    void TestOf279() {
        int[] expected = {3, 3, 31};
        int[] actual = Factorizer.getPrime(279);

        assertArrayEquals(expected, actual, "Prime factors of 279 are 3, 3, 31");
    }

    @Test
    void bigPrime() {
        int[] expected = {2531}; // 13 is prime
        int[] actual = Factorizer.getPrime(2531);

        assertArrayEquals(expected, actual, "2531 is prime");
    }

    @Test
    void TestOf1() {
        int[] expected = {}; // no prime factors
        int[] actual = Factorizer.getPrime(1);

        assertArrayEquals(expected, actual, "1 has no factors");
    }

    @Test
    void TestOfZero() {
        int[] expected = {}; // no prime factors
        int[] actual = Factorizer.getPrime(0);

        assertArrayEquals(expected, actual, "0 has no factors");
    }
}
