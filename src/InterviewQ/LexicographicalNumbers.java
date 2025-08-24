package InterviewQ;

import java.util.ArrayList;
import java.util.List;

public class LexicographicalNumbers {
    public static void main(String[] args) {
        System.out.println(lexicalOrder(2));
        System.out.println(lexicalOrder(3));
        System.out.println(lexicalOrder(13));
    }

    private static List<Integer> lexicalOrder(int n) {
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            result.add(i);
        }

        result.sort((a, b) -> {
            String aStr = a.toString();
            String bStr = b.toString();
            return aStr.compareTo(bStr);
        });

        return result;
    }
}
