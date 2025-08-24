package InterviewQ;

public class MinimumOperationstoMakeArraySumDivisiblebyK {
    public static void main(String[] args) {
        System.out.println(minOperations(new int[]{3,9,7}, 5));
        System.out.println(minOperations(new int[]{2,9,4}, 6));
        System.out.println(minOperations(new int[]{4,1,3}, 4));
    }
    private static int minOperations(int[] nums, int k) {
        int sum = 0;
        for(int digit : nums){
            sum += digit;
        }
        if(sum % k == 0){
            return 0;
        }else{
            return sum % k;
        }
    }
}
