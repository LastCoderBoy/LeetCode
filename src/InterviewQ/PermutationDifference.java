package InterviewQ;

public class PermutationDifference {
    public static void main(String[] args) {
        System.out.println(findPermutationDifference("abc", "bac"));
        System.out.println(findPermutationDifference("abcde", "edbac"));
    }

    private static int findPermutationDifference(String s, String t) {
        int diff = 0;
        for(int i=0; i<s.length(); i++){
            diff += Math.abs(i - t.indexOf(s.charAt(i)));
        }
        return diff;
    }
}
