package com.company;

public class PalindromeProgram {

    static public boolean palindrome(String stringToCheck)
    {
        for(int i = 0, j = stringToCheck.length()-1; i < j ; i++, j--) {
            if(stringToCheck.charAt(i) != stringToCheck.charAt(j)) {
                return false;
            }
        }
        return true;
    }
}
