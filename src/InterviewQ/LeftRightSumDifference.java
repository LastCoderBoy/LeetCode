package InterviewQ;

import java.util.Arrays;

public class LeftRightSumDifference {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(leftRightDifference(new int[]{10, 4, 8, 3})));
        System.out.println(Arrays.toString(leftRightDifference(new int[]{1})));
    }
    private static int[] leftRightDifference(int[] nums) {
        int[] ans = new int[nums.length];

        int sum = 0;
        for(int i = 0; i<nums.length; i++){
            sum += nums[i];
            ans[i] = sum;
        }

        sum = 0;
        for(int i = nums.length-1; i>=0; i--){
            sum += nums[i];
            ans[i] = Math.abs(ans[i] - sum);
        }

        return ans;
    }

}
