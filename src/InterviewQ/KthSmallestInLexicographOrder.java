package InterviewQ;

import java.util.ArrayList;
import java.util.List;

public class KthSmallestInLexicographOrder {
    public static void main(String[] args) {

    }
    public int findKthNumber(int n, int k) {
        int current = 1;
        int count = 1;

        while (count < k) {
            long step = calculateSteps(n, current, current + 1);
            if (step + count <= k) {
                current += 1;
                count += step;
            } else {
                current *= 10;
                count += 1;
            }
        }

        return current;
    }

    private static long calculateSteps(long n, long current, long next) {
        long steps = 0;
        while (current <= n) {
            steps += Math.min(n + 1, next) - current;
            current *= 10;
            next *= 10;
        }
        return steps;
    }
}
