package LeetCode.HashingVariations;

import java.util.HashMap;

/*
https://leetcode.com/problems/isomorphic-strings/description/
 */
public class IsomorphicStrings {
    public boolean isIsomorphic(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Character> smap = new HashMap<>();
        HashMap<Character, Character> tmap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char skey = s.charAt(i);
            char tkey = t.charAt(i);

            if (smap.containsKey(skey) && smap.get(skey) != tkey)
                return false;
            else
                smap.put(skey, tkey);

            if (tmap.containsKey(tkey) && tmap.get(tkey) != skey)
                return false;
            else
                tmap.put(tkey, skey);

        }

        return true;
    }
}
