package LeetCode.HashingVariations;

import java.util.HashMap;

/*
https://leetcode.com/problems/word-pattern/description/
 */
public class WordPattern {

    public boolean wordPattern(String pattern, String s) {

        String[] words = s.split(" ");

        if (pattern.length() != words.length)
            return false;
        HashMap<Character, String> pmap = new HashMap<>();
        HashMap<String, Character> smap = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char pkey = pattern.charAt(i);
            String skey = words[i];

            if (pmap.containsKey(pkey) && !pmap.get(pkey).equals(skey))
                return false;
            else
                pmap.put(pkey, skey);

            if (smap.containsKey(skey) && smap.get(skey) != pkey)
                return false;
            else
                smap.put(skey, pkey);
        }
        return true;
    }
}
