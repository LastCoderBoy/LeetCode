package InterviewQ;

import java.util.HashMap;

public class ReverseDegreeOfString {
    public static void main(String[] args) {
        System.out.println(reverseDegree("abc"));
        System.out.println(26 - ('b' - 'a'));
    }

    private static int reverseDegree(String s) {
        int index = 1;
        int sum =0;
        for(char c : s.toCharArray()){
            sum += (26 - (c - 'a')) * index;
            index++;
        }
        return sum;
    }
}
