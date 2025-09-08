package org.example;

import java.util.ArrayList;
import java.util.List;

public class Factorizer {

    public static int[] getPrime(int n) {
        List<Integer> factors = new ArrayList<>();

        // If one or zero it has no prime factors
        if (n <= 1) {
            return new int[]{};  
        }

        // keep dividing by 2 until uneven
        while (n % 2 == 0) {
            factors.add(2);
            n /= 2;
        }

        // Factor out odd numbers
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            while (n % i == 0) {
                factors.add(i);
                n /= i;
            }
        }

        // add remainder sincee it should be prime
        if (n > 2) {
            factors.add(n);
        }

        // found this on stackoverflow not sure how it works but it makes it into a proper array otherwise i get a weird error
        return factors.stream().mapToInt(Integer::intValue).toArray();
    }
}
