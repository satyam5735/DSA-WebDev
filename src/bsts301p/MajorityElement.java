package bsts301p;
// Boyer-Moore Voting Algorithm. It allows you to find the majority element in linear time O(n) and constant space O(1).
import java.io.*;
import java.util.*;

public class MajorityElement {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            int[] nums = new int[n];

            for (int i = 0; i < n; i++) {
                nums[i] = scanner.nextInt();
            }

            System.out.println(findMajorityElement(nums));
        }
        scanner.close();
    }

    /**
     * Boyer-Moore Voting Algorithm to find the majority element.
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static int findMajorityElement(int[] nums) {
        int count = 0;
        int candidate = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }

            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;
    }
}

