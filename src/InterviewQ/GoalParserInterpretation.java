package InterviewQ;

public class GoalParserInterpretation {
    public static void main(String[] args) {
        System.out.println(interpret("G()()()()(al)"));
        System.out.println(interpret("(al)G(al)()()G"));
    }

    private static String interpret(String command) {
        String[] s = command.split("()");
        StringBuilder result = new StringBuilder();

        boolean condition = false;
        for(int i=0; i<s.length; i++){
            if(s[i].equals("G")){
                result.append("G");
            }
            if(s[i].equals("(")){
                condition = true;
            }
            if(s[i].equals(")") && condition){
                result.append("o");
                condition = false;
            }
            if(s[i].equals("a") && condition){
                result.append("al");
                i += 2;
                condition = false;
            }
        }

        return result.toString();
    }
}
