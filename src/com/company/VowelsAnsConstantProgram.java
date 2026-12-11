package com.company;

public class VowelsAnsConstantProgram {

    static public int[] checkVowelsAndConstant(String stringToCheck)
    {
        int vowels = 0 , constants = 0;
        char[] stringToCheckArray = stringToCheck.toLowerCase().toCharArray();

        for (char c : stringToCheckArray){

            if (!Character.isLetter(c)) continue;

            if ("aeiou".indexOf(c) >= 0)
                vowels++;
            else
                constants++;

        }

        return new int[] {vowels , constants};
    }
}
