
package day2;
import java.util.Arrays;

public class palli {
    public static void main(String[] args) {
        String str = "Madam";
        String s = str.toLowerCase();
        int left = 0, right = s.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println(str + " is a palindrome");
        } else {
            System.out.println(str + " is not a palindrome");
        }
    }
}

