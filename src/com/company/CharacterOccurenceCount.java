package com.company;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterOccurenceCount {

    static public Map<Character, Integer> checkCharacterOccurence(String s)
    {
        Map<Character, Integer> m = new LinkedHashMap<>();

        for(char c : s.toCharArray())
        {
            m.merge(c, 1,Integer::sum);
        }
        return m;
    }

    static public int[] checkCharacterOccurenceWithoutCollection(String s)
    {
        int[] occurence = new int[256];

        for (char c : s.toCharArray())
        {
            occurence[c]++;
        }

        for (int i = 0; i < 256; i++) {
            if(occurence[i] > 1)
                System.out.println( i + "   " + (char)i);

        }
        return occurence;
    }

    static public Character firstNonRepeatingCharacter(String s)
    {
        Map<Character,Integer> m = checkCharacterOccurence(s);

        for (Map.Entry<Character, Integer> c : m.entrySet())
        {
            if(c.getValue()==1)
                return c.getKey();
        }

        return null;
    }
}
