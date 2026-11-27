
import java.util.*;
public class LongestValidParenthesis {
    public static int longestValidParentheses(String s) {

        int n = s.length();
        int max = 0;
        int open = 0;
        int close = 0;
        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                max = Math.max(max, open * 2);
            }
            else if (close > open) {
                open = 0;
                close = 0;
            }
        }
        open = 0;
        close = 0;

        for (int i = n - 1; i >= 0; i--) {

            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                max = Math.max(max, open * 2);
            }
            else if (open > close) {
                open = 0;
                close = 0;
            }
        }

        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter parentheses string: ");
        String s = sc.nextLine();
        int n = s.length();
        int ans = 0;
        ans = longestValidParentheses(s);
        System.out.println("Longest Valid Parentheses Length: " + ans);

    }
}
