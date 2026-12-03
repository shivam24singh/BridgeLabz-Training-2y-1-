package LeetCode;

public class ReverseWords {
    public static void main(String[] args) {
        String s = "Let's take LeetCode Contest";

        String[] words = s.split(" ");
        String ans = "";

        for(int i = 0; i < words.length; i++) {
            StringBuilder sb = new StringBuilder(words[i]);
            ans = ans + sb.reverse().toString() + " ";
        }

        System.out.println(ans.trim());
    }
}