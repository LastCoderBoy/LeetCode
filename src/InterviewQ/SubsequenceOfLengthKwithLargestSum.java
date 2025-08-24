package InterviewQ;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SubsequenceOfLengthKwithLargestSum {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(maxSubsequence(new int[]{2, 1, 3, 3}, 2)));
        System.out.println(Arrays.toString(maxSubsequence(new int[]{-1,-2,3,4}, 3)));
        System.out.println(Arrays.toString(maxSubsequence(new int[]{3,4,3,3}, 2)));
    }
    private static int[] maxSubsequence(int[] nums, int k) {
        int[] tempArray = Arrays.copyOf(nums, nums.length);
        int index =nums.length-1;
        int inc =0;
        int[] result = new int[k];

        Integer[] indices = new Integer[nums.length];
        for (int i = 0; i < indices.length; i++) {
            indices[i] = i;
        }

        // Sort the Indices based on the Values
        Arrays.sort(indices, Comparator.comparingInt(a -> nums[a]));

        // Add the indices to the Result
        while(inc < k){
            result[inc] = indices[index];
            index--;
            inc++;
        }

        // Sort the Indices
        Arrays.sort(result);

        // Call the values from TempArray based on the indices
        for(int i=0; i< result.length; i++){
            result[i] = tempArray[result[i]];
        }

        return result;
    }
}
