package bsts301p;

import java.util.Scanner;

public class factorial {
    public static int factorial(int n){
        if (n == 0 || n == 1) return 1;
        return n * factorial(n-1);
    }
    public static int factorial2(int m){
        if (m == 0 || m == 1) return 1;
        return m * factorial2(m-1);
    }
    public static void main(String args[]){
        System.out.print(factorial(3) * factorial2(4));
    }
}
