package InterviewQ;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class PrefixOfTwoCommonArrays {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(findThePrefixCommonArray(
                new int[]{1, 3, 2, 4},
                new int[]{3, 1, 2, 4}
        )));
        System.out.println(Arrays.toString(findThePrefixCommonArray(
                new int[]{2,3,1},
                new int[]{3, 1, 2}
        )));
    }

    private static int[] findThePrefixCommonArray(int[] A, int[] B) {

        ArrayList<Integer> aList = new ArrayList<>(Arrays
                .stream(A).boxed().collect(Collectors.toList()));

        ArrayList<Integer> bList = new ArrayList<>(Arrays
                .stream(B).boxed().collect(Collectors.toList()));

        int[] prefixResult = new int[A.length];

        for(int i=0; i<aList.size(); i++){
            int total = 0;
            List<Integer> subList = aList.subList(0, i+1);
            for(int j=0; j<=i; j++){
                if(subList.contains(bList.get(j))){
                    total++;
                }
            }
            prefixResult[i] = total;
        }
        return prefixResult;
    }
}
