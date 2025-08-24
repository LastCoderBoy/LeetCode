package InterviewQ;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class GroupThePeopleBasedOnGroupSize {
    public static void main(String[] args) {
        System.out.println(groupThePeople(new int[]{2,1,3,3,3,2}));
        System.out.println(groupThePeople(new int[]{3,3,3,3,3,1,3}));
    }

    private static List<List<Integer>> groupThePeople(int[] groupSizes) {
        HashMap<Integer, List<Integer>> studentWithGroup = new HashMap<>();

        for(int i=0; i<groupSizes.length; i++){

            int groupSize = groupSizes[i];

            studentWithGroup.computeIfAbsent(groupSize, k -> new ArrayList<>());

            studentWithGroup.get(groupSize).add(i);
        }

        List<List<Integer>> result = new ArrayList<>();

        for(Integer key : studentWithGroup.keySet()){
            List<Integer> groupSize = studentWithGroup.get(key);
            int splitPart = groupSize.size() / key;
            List<List<Integer>> subResults = splitList(groupSize, splitPart);
            result.addAll(subResults);
        }

        return result;
    }

    private static List<List<Integer>> splitList(List<Integer> list, int n) {
        List<List<Integer>> result = new ArrayList<>();
        int size = list.size();
        int partSize = size / n;
        int remainder = size % n;

        int start = 0;
        for (int i = 0; i < n; i++) {
            int end = start + partSize + (i < remainder ? 1 : 0);
            result.add(list.subList(start, end));
            start = end;
        }

        return result;
    }
}
