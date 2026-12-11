package com.company;

import java.util.Map;

public class ReverseStringProgram {

    public static void main(String[] args) {

        System.out.println("Reverted string is: " + ReverseStringProgram.reverseString("My name is Ashwini"));


        System.out.println("Is palindrome: " +PalindromeProgram.palindrome("Ashwini"));
        System.out.println("Is palindrome: " +PalindromeProgram.palindrome("madam"));

        int[] result = VowelsAnsConstantProgram.checkVowelsAndConstant("Ashwini 12#");
        System.out.println("Vowels: " + result[0] + " Constants: " + result[1]);

        Map<Character, Integer> occurenceResult = CharacterOccurenceCount.checkCharacterOccurence("HELLOW hellow");
        System.out.println(occurenceResult);

        CharacterOccurenceCount.checkCharacterOccurenceWithoutCollection("hello");

        Character c = CharacterOccurenceCount.firstNonRepeatingCharacter("abcdabcdefefghihijkl");
        System.out.println("First Non Repeating Character: " + c);

        System.out.println("Reverse words in the string: " + reverseWords("I am Ashwini Gite"));
    }

    static public String reverseString(String originalString)
    {
        char[] originalStringArray = originalString.toCharArray();

        for (int i = 0, j = originalStringArray.length - 1; i < j; i++, j--) {
            char temp = originalStringArray[i];
            originalStringArray[i] = originalStringArray[j];
            originalStringArray[j] = temp;
        }

        return new String(originalStringArray);
    }

    static public String reverseWords(String s)
    {
        String[] arr = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (int i = arr.length - 1 ; i >= 0 ; i--) {
            sb.append(arr[i]).append(i != 0 ? " " : "");
        }

        return sb.toString();
    }
}