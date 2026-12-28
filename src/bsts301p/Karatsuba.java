package bsts301p;

import java.io.*;
import java.util.*;
import java.util.*;
import java.math.BigInteger;

public class Karatsuba {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */

        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNext()) {
            String xStr = scanner.next();
            if (scanner.hasNext()) {
                String yStr = scanner.next();

                // Use BigInteger to parse binary strings safely without 64-bit overflow
                BigInteger x = new BigInteger(xStr, 2);
                BigInteger y = new BigInteger(yStr, 2);

                // Calculate and print the product in base-10
                System.out.println(karatsuba(x, y));
            }
        }
        scanner.close();
    }

    /**
     * Core Karatsuba algorithm using BigInteger for arbitrary precision.
     */
    public static BigInteger karatsuba(BigInteger x, BigInteger y) {
        // Base case: if either number is small enough, multiply directly
        // Using bitLength <= 32 as a safe threshold
        if (x.bitLength() <= 32 || y.bitLength() <= 32) {
            return x.multiply(y);
        }

        // Find the maximum bit length to determine the split point
        int n = Math.max(x.bitLength(), y.bitLength());
        int half = n / 2;

        // Split x and y into Left (High) and Right (Low) halves safely using BigInteger methods
        BigInteger xL = x.shiftRight(half);
        BigInteger xR = x.subtract(xL.shiftLeft(half));

        BigInteger yL = y.shiftRight(half);
        BigInteger yR = y.subtract(yL.shiftLeft(half));

        // Recursive steps
        BigInteger p1 = karatsuba(xL, yL);
        BigInteger p2 = karatsuba(xR, yR);
        BigInteger p3 = karatsuba(xL.add(xR), yL.add(yR));

        // Combine steps using BigInteger shiftLeft
        BigInteger middle = p3.subtract(p1).subtract(p2);

        return p1.shiftLeft(2 * half).add(middle.shiftLeft(half)).add(p2);
    }
}
