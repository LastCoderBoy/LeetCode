package InterviewQ;

import java.util.ArrayList;
import java.util.List;

public class NumberofMaximumBitwiseORSubsets {
    public static void main(String[] args) {
//        System.out.println( 3 | 5);
        System.out.println(countMaxOrSubsets(new int[]{1,1,2}));
        System.out.println(countMaxOrSubsets(new int[]{3,2,1,5}));
        System.out.println(countMaxOrSubsets(new int[]{2,2,2}));
        System.out.println(countMaxOrSubsets(new int[]{3,1}));
    }

    private static int countMaxOrSubsets(int[] nums) {
        int orResult = 0;
        for(int i=0; i<nums.length; i++){
            orResult |= nums[i];
        }
        int total = 0;
        List<List<Integer>> allSubs = generateSubsets(nums);
        for(int i=0; i<allSubs.size(); i++){
            int innerOrResult = 0;
            for(int j=0; j<allSubs.get(i).size(); j++){
                innerOrResult |= allSubs.get(i).get(j);
            }
            if(innerOrResult == orResult){
                total++;
            }
        }

        return total;
    }

    public static List<List<Integer>> generateSubsets(int[] nums) {
        int n = nums.length;
        List<List<Integer>> allSubs = new ArrayList<>();
        for (int i = 0; i < (1 << n); i++) {
            List<Integer> sub = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) > 0)
                    sub.add(nums[j]);
            }
            allSubs.add(sub);
        }

        return allSubs;
    }
}
