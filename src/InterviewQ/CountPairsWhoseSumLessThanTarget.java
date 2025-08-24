package InterviewQ;

import java.util.ArrayList;
import java.util.List;

public class CountPairsWhoseSumLessThanTarget {
    public static void main(String[] args) {
        System.out.println(countPairs(new ArrayList<>(List.of(-1,1,2,3,1)), 2));
        System.out.println(countPairs(new ArrayList<>(List.of(-6,2,5,-2,-7,-1,3)), -2));
    }

    private static int countPairs(List<Integer> nums, int target) {
        int pairs = 0;
        for(int i=0; i<nums.size(); i++){
            for(int j= i+1; j<nums.size(); j++){
                if(nums.get(i) + nums.get(j) < target){
                    pairs++;
                }
            }
        }
        return pairs;
    }
}
