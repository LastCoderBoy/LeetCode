package InterviewQ;

import java.util.*;

public class MostFrequentVowelAndConsonant {
    public static void main(String[] args) {
        System.out.println(maxFreqSum("successes"));
        System.out.println(maxFreqSum("aeiaeia"));
    }

    private static int maxFreqSum(String s) {

        boolean[] vowel = new boolean[26];
        for (char c : new char[]{'a', 'e', 'i', 'o', 'u'}) {
            vowel[c - 'a'] = true;
        }

        int[] vow = new int[26];
        int[] cons = new int[26];

        for (char ch : s.toCharArray()) {
            int idx = ch - 'a';
            if (vowel[idx]) {
                vow[idx]++;
            } else {
                cons[idx]++;
            }
        }

        int maxVow = 0;
        int maxCons = 0;

        for (int i = 0; i < 26; i++) {
            maxVow = Math.max(maxVow, vow[i]);
            maxCons = Math.max(maxCons, cons[i]);
        }

        return maxVow + maxCons;

//        HashMap<Character, Integer> vowels = new HashMap<>(Map.of('a',0,'e',0,'i',0,'u',0,'o',0));
//        HashMap<Character, Integer> consonants = new HashMap<>();
//
//        for(int i=0; i<s.length(); i++){
//            if(vowels.containsKey(s.charAt(i))){
//                vowels.put(s.charAt(i), vowels.getOrDefault(s.charAt(i), 0) + 1 );
//            }
//            else{
//                consonants.put(s.charAt(i), consonants.getOrDefault(s.charAt(i), 0) + 1 );
//            }
//        }
//
//        int maxVowel = 0;
//        int maxCons = 0;
//        for(int val : vowels.values()){
//            maxVowel = Math.max(maxVowel, val);
//        }
//        for(int val : consonants.values()){
//            maxCons = Math.max(maxCons, val);
//        }
//        return maxCons + maxVowel;
    }
}
