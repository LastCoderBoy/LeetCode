package InterviewQ;

import java.util.ArrayList;
import java.util.List;

public class BinaryStringWithoutAdjacentZeros {
    public static void main(String[] args) {
        System.out.println(validStrings(4));
        System.out.println(validStrings(3));
        System.out.println(validStrings(1));
    }
    private static List<String> validStrings(int n) {
        StringBuilder subString = new StringBuilder();
        List<String> result = new ArrayList<>();
        for(int i=0; i<n; i++){
            subString.append("1");
        }
        result.add(subString.toString());

        int index = 0;
        while(n > 0){
            StringBuilder temp = new StringBuilder(subString.toString());
            temp.replace(index, index+1, "0");
            result.add(temp.toString());
            index++;
            n--;
        }
        return result;
    }
}
