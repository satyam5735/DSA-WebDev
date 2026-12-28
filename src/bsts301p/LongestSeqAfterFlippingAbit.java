package bsts301p;

import java.io.*;
import java.util.*;

public class LongestSeqAfterFlippingAbit {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNext()) {
            String input = scanner.next();
            try {
                // Parse using parseUnsignedInt to cleanly handle values outside signed 32-bit limits
                int n = Integer.parseUnsignedInt(input);
                System.out.println(flipBit(n));
            } catch (NumberFormatException e) {
                // Return 0 or handle format issues gracefully if input is corrupt
                System.out.println(0);
            }
        }
        scanner.close();
    }

    /**
     * Finds the length of the longest sequence of consecutive 1s
     * that can be created by flipping exactly one bit.
     */
    public static int flipBit(int n) {
        // Edge case: If all bits are 1s, the max sequence possible is 32
        if (~n == 0) {
            return 32;
        }

        int currentLen = 0;
        int previousLen = 0;
        int maxLen = 1; // You can always flip at least one 0 to get a sequence of length 1

        // Loop through all bits until no more set bits remain
        while (n != 0) {
            // Check if the current least significant bit is 1
            if ((n & 1) == 1) {
                currentLen++;
            }
            // If the current bit is 0
            else {
                // Look ahead to the next bit. If it is 1, keep currentLen as a bridge.
                // Otherwise, reset previousLen to 0.
                previousLen = ((n & 2) == 0) ? 0 : currentLen;
                currentLen = 0;
            }

            // Calculate potential length if we flipped the 0 sitting between these blocks
            maxLen = Math.max(maxLen, currentLen + previousLen + 1);

            // Unsigned right shift (>>>) pushes clean 0s from the left
            n >>>= 1;
        }

        return maxLen;
    }
}

