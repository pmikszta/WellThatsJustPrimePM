package org.example;

import java.util.List;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

      //repeated tests each one formats things with system out and then calls factorizer 
        int testnum = 279; 
        int[] primeFactors = Factorizer.getPrime(testnum);

        System.out.print("\nPrime factors of " + testnum + ":\n ");

        for (int factors : primeFactors) {
            System.out.print(factors + " ");
        }
        System.out.print("\n\n");




        int testnum2 = 74; 
        int[] primeFactors2 = Factorizer.getPrime(testnum2);

        System.out.print("\nPrime factors of " + testnum2 + ":\n ");

        for (int factors : primeFactors2) {
            System.out.print(factors + " ");
        }
        System.out.print("\n\n");



        int testnum3 = 1547; 
        int[] primeFactors3 = Factorizer.getPrime(testnum3);

        System.out.print("\nPrime factors of " + testnum3 + ":\n ");

        for (int factors : primeFactors3) {
            System.out.print(factors + " ");
        }
        System.out.print("\n\n");


        int testnum4 = 1; 
        int[] primeFactors4 = Factorizer.getPrime(testnum4);

        System.out.print("\nPrime factors of " + testnum4 + ":\n ");

        for (int factors : primeFactors4) {
            System.out.print(factors + " ");
        }
        System.out.print("\n\n");
    }
}
