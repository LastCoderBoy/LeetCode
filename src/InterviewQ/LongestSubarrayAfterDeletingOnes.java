package InterviewQ;

public class LongestSubarrayAfterDeletingOnes {
    private static int longestSubarray(int[] nums) {
        int totalLength = 0, prev=0;
        boolean isZeroPresent = false;
        int current =0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] == 1){
                current++;
            }
            else if(nums[i] == 0) {
                prev = current;
                current = 0;
                isZeroPresent = true;
            }
            totalLength = Math.max(totalLength, prev+current);
        }
        if(!isZeroPresent){
            totalLength = current-1;
        }
        return totalLength;
    }

    public static void main(String[] args) {
        System.out.println(longestSubarray(new int[]{0,1,1,1,0,1,1,0,1}));
        System.out.println(longestSubarray(new int[]{0,0,0,0}));
        System.out.println(longestSubarray(new int[]{1,1,1,1}));
        System.out.println(longestSubarray(new int[]{1,1,0,1}));
    }
}
