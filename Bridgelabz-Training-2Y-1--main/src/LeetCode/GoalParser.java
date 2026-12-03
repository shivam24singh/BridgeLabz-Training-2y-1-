package LeetCode;

public class GoalParser {
    public static void main(String[] args) {
        String command = "G()(al)";
        String ans = "";

        for(int i = 0; i < command.length(); i++) {
            if(command.charAt(i) == 'G') {
                ans += "G";
            }
            else if(command.charAt(i) == '(') {
                if(command.charAt(i + 1) == ')') {
                    ans += "o";
                }
                else {
                    ans += "al";
                }
            }
        }

        System.out.println(ans);
    }
}