package InterviewQ;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class DistributeCandiesII {
    public static void main(String[] args) {
//        System.out.println(distributeCandies(5, 2));
//        System.out.println(distributeCandies(3, 3));
        System.out.println(distributeCandies(41, 32));
    }

    private static long distributeCandies(int n, int limit) {
        // Sum should be = n
        // each digit <= limit
        // distribute among 3 children
        // return total ways

//        long ans = 0;
//        for (int i = 0; i <= Math.min(limit, n); i++) {
//            if (n - i > 2 * limit) {
//                continue;
//            }
//            ans += Math.min(n - i, limit) - Math.max(0, n - i - limit) + 1;
//        }
//        return ans;

        // ANOTHER SOLUTION

        HashSet<List<Integer>> storage = new HashSet<>();
        for(int m=0; m<=limit; m++){
            for(int j=0; j<=limit; j++){
                int firstTwoSum = j+m;
                for(int k=limit; k>=0; k--){
                    if(firstTwoSum + k == n){
                        List<Integer> oneWay = new ArrayList<>();
                        oneWay.add(m);
                        oneWay.add(j);
                        oneWay.add(k);
                        storage.add(oneWay);
                    }
                }
            }
        }
        return storage.size();
    }
}
