package LeetCode;

public class AddStrings {
    public static void main(String[] args) {
        String num1 = "123";
        String num2 = "456";

        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;

        String ans = "";

        while(i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;

            if(i >= 0) {
                sum += num1.charAt(i) - '0';
                i--;
            }

            if(j >= 0) {
                sum += num2.charAt(j) - '0';
                j--;
            }

            ans = (sum % 10) + ans;
            carry = sum / 10;
        }

        System.out.println(ans);
    }
}