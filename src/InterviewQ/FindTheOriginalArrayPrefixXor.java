package InterviewQ;

import java.util.Arrays;

public class FindTheOriginalArrayPrefixXor {
    public static void main(String[] args) {
        System.out.println(5 ^ 2);
        System.out.println(0 ^ 2);


        System.out.println(Arrays.toString(findArray(new int[] {5, 2, 0, 3, 1})));
    }

    private static int[] findArray(int[] pref) {
        int[] result = new int[pref.length];
        result[0] = pref[0];
        for(int i=1; i<pref.length; i++){
            result[i] = pref[i] ^ pref[i-1];
        }
        return result;
    }
}
