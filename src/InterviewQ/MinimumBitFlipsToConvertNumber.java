package InterviewQ;

public class MinimumBitFlipsToConvertNumber {
    public static void main(String[] args) {
        System.out.println(minBitFlips(10, 7));
        System.out.println(minBitFlips(3, 4));
        System.out.println(countBits(13));
    }


    private static int countBits(int n){
        int count=0;
        while (n != 0) {
            count++;
            n &= (n - 1);
        }
        return count;

    }

    private static int minBitFlips(int start, int goal) {
        String startStr = Integer.toBinaryString(start);
        String goalStr = Integer.toBinaryString(goal);

        int maxLength = Math.max(startStr.length(), goalStr.length());

        startStr = String.format("%" + maxLength + "s", startStr).replace(' ', '0');
        goalStr = String.format("%" + maxLength + "s", goalStr).replace(' ', '0');


        int min = 0;
        for(int i=0 ; i<startStr.length(); i++){
            if(startStr.charAt(i) != goalStr.charAt(i)){
                min++;
            }
        }
        return min;
    }
}
