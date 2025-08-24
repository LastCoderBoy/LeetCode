package InterviewQ;

import java.util.Stack;

public class LexicographicallyMinimumStringAfterRemovingStars {
    public static void main(String[] args) {
        System.out.println(clearStars("abc*de*"));
        System.out.println(clearStars("de*"));
        System.out.println(clearStars("aaba*"));
        System.out.println(clearStars("abc"));
        System.out.println(clearStars("a*q"));
    }

    private static String clearStars(String s) {
        // aaba*

        Stack<Character> letters = new Stack<>();
        char temp;
        char characterToBeDeleted = ' ';
        int charIndexToBeDeleted = 0;
        int smallIndex = 0;
        for(char c : s.toCharArray()){
            if(!letters.isEmpty() && s.contains("*")) {
                if(c == '*'){
                    letters.remove(charIndexToBeDeleted);
                    charIndexToBeDeleted = 0;
                    continue;
                }
                temp = letters.peek();
                int compareRes = String.valueOf(temp).compareTo(String.valueOf(c));
                boolean condition = true;
                if(!Character.isWhitespace(characterToBeDeleted)){
                    compareRes = String.valueOf(characterToBeDeleted).compareTo(String.valueOf(c));
                    characterToBeDeleted = (compareRes < 0) ? characterToBeDeleted : c;
                    condition = false;
                }
                if (compareRes < 0 && condition) {
                    characterToBeDeleted = temp;
                    charIndexToBeDeleted = smallIndex-1;
                }
            }
            letters.push(c);
            smallIndex++;
        }
        StringBuilder result = new StringBuilder();
        while(!letters.isEmpty()){
            result.append(letters.pop());
        }
        return result.reverse().toString();
    }
}
