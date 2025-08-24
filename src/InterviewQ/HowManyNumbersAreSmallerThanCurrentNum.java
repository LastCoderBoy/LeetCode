package InterviewQ;

import java.util.Arrays;
import java.util.HashMap;

public class HowManyNumbersAreSmallerThanCurrentNum {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(smallerNumbersThanCurrent(new int[]{8, 1, 2, 2, 3})));
    }

//    private static int[] smallerNumbersThanCurrent(int[] nums) {
//        int[] result = new int[nums.length];
//        for(int i=0; i<nums.length; i++){
//            int current = nums[i];
//            int counter = 0;
//            for(int j=0; j<nums.length; j++){
//                if(current > nums[j] && j != i){
//                    counter++;
//                }
//            }
//            result[i] = counter;
//        }
//        return result;
//    }

    private static int[] smallerNumbersThanCurrent (int[] nums){
        HashMap<Integer,Integer> map=new HashMap<>();
        int[] temp=Arrays.copyOf(nums,nums.length);
        Arrays.sort(temp);
        for(int i=0;i<nums.length;i++){
            map.putIfAbsent(temp[i],i);
        }
        int[] res=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            res[i]=map.get(nums[i]);
        }
        return res;
    }
}
