package bsts301p;

import java.util.*;

public class HRGlass {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter multiplicand: ");
        int m = sc.nextInt();

        System.out.print("Enter multiplier: ");
        int q = sc.nextInt();

        int n = 4;       // number of bits
        int A = 0;
        int Q = q;
        int M = m;
        int Q_1 = 0;

        for (int i = 0; i < n; i++) {

            int Q0 = Q & 1;

            if (Q0 == 1 && Q_1 == 0)
                A = A - M;

            else if (Q0 == 0 && Q_1 == 1)
                A = A + M;

            // Arithmetic right shift of A,Q,Q-1
            Q_1 = Q & 1;
            Q = (Q >>> 1) | ((A & 1) << (n - 1));
            A = A >> 1;
        }

        int result = (A << n) | (Q & ((1 << n) - 1));

        System.out.println("Result = " + result);
    }
}