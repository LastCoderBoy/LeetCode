package InterviewQ;

public class AdjacentDifferenceInCircularArray {
    public static void main(String[] args) {
//        System.out.println(maxAdjacentDistance(new int[]{1,2,4}));
        System.out.println(maxAdjacentDistance(new int[]{-2,1,-5}));
    }

    private static int maxAdjacentDistance(int[] nums) {

        int maxDiff = 0;
        for(int i=1; i<nums.length; i++){
            int currentAbs = Math.abs(nums[i-1] - nums[i]);
            if(maxDiff < currentAbs){
                maxDiff = currentAbs;
            }
            if(i == nums.length-1){
                currentAbs = Math.abs(nums[0] - nums[i]);
            }
            if(maxDiff < currentAbs){
                maxDiff = currentAbs;
            }
        }

        return maxDiff;
    }
}
