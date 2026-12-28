package bsts301p;

public class MazEqm {
    // Sum left == right
    public static int maxEq(int[] nums) {
        int total = 0;
        for (int x : nums){
            total += x;
        }
        int leftSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i=0; i<nums.length; i++){
            leftSum += nums[i];
            int rightSum = total - leftSum - nums[i];

            if(leftSum == rightSum){
                maxSum = Math.max(maxSum, leftSum);
            }
        }
        return maxSum;
    }
}
