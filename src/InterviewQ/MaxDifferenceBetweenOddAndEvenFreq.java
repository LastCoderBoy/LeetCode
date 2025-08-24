package InterviewQ;

import java.util.HashMap;
import java.util.Map;

public class MaxDifferenceBetweenOddAndEvenFreq {
    public static void main(String[] args) {
        System.out.println(maxDifference("aaaaabbc"));
        System.out.println(maxDifference("tzt"));
        System.out.println(maxDifference("zgzaaa"));
        System.out.println(maxDifference("aaaaabbcbbbb"));
    }

    private static int maxDifference(String s) {
        int forOdd = 0, forEven = 200;

        Map<Character, Integer> freq = new HashMap<>();
        for(char c : s.toCharArray()){
            freq.put(c, freq.getOrDefault(c, 0)+1);
        }

        for(int i : freq.values()){
            if(i % 2 == 0 && i < forEven){
                forEven = i;
            }
            if(i % 2 != 0 && i > forOdd){
                forOdd = i;
            }
        }
        return forOdd-forEven;
    }
}
