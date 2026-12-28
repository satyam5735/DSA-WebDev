package Revision_Daywise;

//class Trial {
//    public static String mergeAlternately(String word1, String word2) {
//        int maxLength = Math.max(word1.length(), word2.length());
//        StringBuilder result = new StringBuilder();
//        for (int i = 0; i < maxLength; i++) {
//            if(i<word1.length()) {
//                result.append(word1.charAt(i));
//            }
//            if(i<word2.length()) {
//                result.append(word2.charAt(i));
//            }
//        }
//        return result.toString();
//    }
//    public static void main(String[] args) {
//        String word1 = "abc";
//        String word2 = "xyz";
//        System.out.println(mergeAlternately(word1, word2));
//    }
//}

//import java.util.Stack;
//
//class Solution {
//    public int calPoints(String[] operations) {
//        Stack<Integer> result = new Stack<>();
//        // Stack operates on LIFO(Last In First Out)
//        for(String op : operations){
//            if(op.equals("+")){
//                int last = result.pop();
//                int lastsecond = last + result.peek();
//                result.push(last);
//                result.push(lastsecond);
//            }
//            else if(op.equals("D")){
//                result.push(2*result.peek());
//            }
//            else if(op.equals("C")){
//                result.pop();
//            }
//            else{
//                result.push(Integer.parseInt(op));
//            }
//        }
//        int sum = 0;
//        for(int i : result){
//            sum+=i;
//        }
//        return sum;
//    }
//}

//import java.util.HashMap;
//import java.util.Map;
//import java.util.Stack;
//
//class Solution {
//    public boolean isValid(String s) {
//        Stack<Character> stack = new Stack<Character>();
//        Map<Character,Character> CloseToOpen = new HashMap<Character,Character>();
//
//        // Map CLOSING brackets (keys) to OPENING brackets (values)
//        CloseToOpen.put(')','(');
//        CloseToOpen.put(']','[');
//        CloseToOpen.put('}','{');
//
//        for (char c : s.toCharArray()) {
//
//            // If it is a closing bracket
//            if (CloseToOpen.containsKey(c)) {
//                // Stack must not be empty, and the top must match the opening bracket
//                if (!stack.isEmpty() && stack.peek() == CloseToOpen.get(c)) {
//                    stack.pop(); // Match found, remove it
//                } else {
//                    return false; // Mismatch or stack was empty when a close bracket appeared
//                }
//            }
//            else{
//                // It is an opening bracket, push it onto the stack
//                stack.push(c);
//            }
//        }
//        // If the stack is empty, all brackets were matched perfectly
//        return stack.isEmpty(); // all poped out
//    }
//}


import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

//public class Trial {
//    public static void main(String[] args) {
//        // 1. Capture the start time
//        long startTime = System.nanoTime();
//
//        // 2. The loop (Notice we DO NOT print inside the loop)
//        long count = 0;
//        for (int i = 1; i <= 1_000_000_000; i++) {
//            count++;
//        }
//
//        // 3. Capture the end time
//        long endTime = System.nanoTime();
//
//        // 4. Calculate the duration
//        long durationInNanoseconds = endTime - startTime;
//        // Convert to seconds for readability
//        double durationInSeconds = (double) durationInNanoseconds / 1_000_000_000;
//
//        System.out.println("Finished counting to 1 billion!");
//        System.out.println("Time taken: " + durationInSeconds + " seconds");
//    }
//    public static void main (String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String s = sc.nextLine();
//        StringBuilder sb = new StringBuilder();
//        for(int i = 0; i < s.length(); i++){
//            String binary = Integer.toBinaryString((int)s.charAt(i));
//
//            if(binary.length() == 8){
//                sb.append(binary);
//            } else if(binary.length() < 8){
//                sb.append("0" + binary);
//            } else{
//                System.out.println("Error");
//            }
//        }
//        System.out.println(sb);
//        String binary = sb.toString();
//        int left = 0;
//        int right = sb.length()-1;
//        boolean found = true;
//        while(left < right){
//            if(binary.charAt(left) == binary.charAt(right)){
//                found = true;
//                left++;
//                right--;
//            }else{
//                found = false;
//                break;
//            }
//        }
//        if(found){
//            System.out.println("Palindrome");
//        } else{
//            System.out.println("Not Palindrome");
//        }
//    }
//}
import java.util.Arrays;
class Set {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        int nums[] = {3,5,7};
        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }
        int lower = 1;
        int upper = 12;
        int x = lower;
        ArrayList<int[]> list = new ArrayList<>();
        while(x <= upper){
            if(set.contains(x)){
                x++;
            } else{
                int start = x;
                while(!set.contains(x) && x <= upper){
                    x++;
                }
                int end = x - 1;
                int[] pair = {start, end};
                list.add(pair);
            }
        }
        int[][] answer = list.toArray(new int[0][]);
        System.out.println(Arrays.deepToString(answer));
    }
}

