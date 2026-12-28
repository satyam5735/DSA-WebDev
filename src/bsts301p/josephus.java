package bsts301p;

public class josephus {
    public static int josephusTrap(int n, int k) {
        int survivor = 0; // 0-based index for n = 1
        for (int i = 2; i <= n; i++) {
            survivor = (survivor + k) % i;
        }
        return survivor + 1; // Convert to 1-based position
    }

    public static void main(String[] args) {
        System.out.println(josephusTrap(9, 2)); // Output: 4
    }
}

