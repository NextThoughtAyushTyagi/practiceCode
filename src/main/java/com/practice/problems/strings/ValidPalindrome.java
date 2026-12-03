package com.practice.problems.strings;

import com.practice.util.Printer;

/** Valid Palindrome (ignore non-alphanumerics, case-insensitive). Two pointers, O(n). */
public class ValidPalindrome {

    public boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            while (l < r && !Character.isLetterOrDigit(s.charAt(l))) l++;
            while (l < r && !Character.isLetterOrDigit(s.charAt(r))) r--;
            if (Character.toLowerCase(s.charAt(l++)) != Character.toLowerCase(s.charAt(r--))) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        ValidPalindrome s = new ValidPalindrome();
        Printer.check("canal", true, s.isPalindrome("A man, a plan, a canal: Panama"));
        Printer.check("race a car", false, s.isPalindrome("race a car"));
    }
}
