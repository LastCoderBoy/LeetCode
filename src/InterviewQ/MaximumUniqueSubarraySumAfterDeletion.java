package InterviewQ;

import java.util.*;

public class MaximumUniqueSubarraySumAfterDeletion {
    public static void main(String[] args) {
        System.out.println(maxSum(new int[]{1,2,3,4,5}));
        System.out.println(maxSum(new int[]{1,2,-1,-2,1,0,-1}));
        System.out.println(maxSum(new int[]{-100}));
    }

    private static int maxSum(int[] nums) {
        Arrays.sort(nums);
        List<Integer> uniqueNums = new ArrayList<>();
        for(int i : nums){
            if(!uniqueNums.contains(i)) {
                uniqueNums.add(i);
            }
        }
        int maxSum = uniqueNums.get(uniqueNums.size()-1);
        for(int i=uniqueNums.size()-2 ; i>=0; i--){
            if(maxSum < maxSum + uniqueNums.get(i)){
                maxSum += uniqueNums.get(i);
            }else {
                break;
            }
        }
        return maxSum;
    }
}
