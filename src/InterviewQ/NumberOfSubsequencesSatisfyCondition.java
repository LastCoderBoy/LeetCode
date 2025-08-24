package InterviewQ;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NumberOfSubsequencesSatisfyCondition {
    public static void main(String[] args) {
        System.out.println(numSubseq(new int[]{3,5,6,7}, 9));
        System.out.println(numSubseq(new int[]{3,3,6,8}, 10));
        System.out.println(numSubseq(new int[]{2,3,3,4,6,7}, 12));
    }

    private static int numSubseq(int[] nums, int target) {
        int total = 0;
        Arrays.sort(nums);
        int lowIndex = 0;
        int maxIndex = nums.length-1;
        while(lowIndex <= maxIndex){
            int sum = nums[lowIndex] + nums[maxIndex];

            if(sum <= target){
                total += (int) Math.pow(2, maxIndex-lowIndex);
                lowIndex++;
            }
            else maxIndex--;
        }
        return total;
    }
}
