package LeetCode.HashingVariations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/*
https://leetcode.com/problems/group-anagrams/description/
 */
public class GroupAnagrams {

    //3rd
    public List<List<String>> groupAnagrams3(String[] strs) {
        int n = strs.length;

        String[] freqs = new String[n];

        for (int i = 0; i < n; i++) {
            freqs[i] = frequency(strs[i]);
        }

        boolean[] visited = new boolean[n];
        List<List<String>> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (visited[i]) {
                continue;
            }

            List<String> list = new ArrayList<>();
            list.add(strs[i]);
            visited[i] = true;

            for (int j = i + 1; j < n; j++) {
                if (!visited[j] && freqs[i].equals(freqs[j])) {
                    list.add(strs[j]);
                    visited[j] = true;
                }
            }

            result.add(list);
        }

        return result;
    }

    //2nd
    public List<List<String>> groupAnagrams2(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            String key = frequency(str);

            List<String> list = map.getOrDefault(key, new ArrayList<>());
            list.add(str);

            map.put(key, list);
        }

        return new ArrayList<>(map.values());
    }

    private String frequency(String s) {
        s = s.toLowerCase();

        int[] fre = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            fre[c - 'a'] = fre[c - 'a'] + 1;
        }

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < fre.length; i++) {
            if (fre[i] != 0) {
                builder.append((char) (i + 'a'));
                builder.append(fre[i]);
            }
        }

        return builder.toString();
    }

    // 1st
    public List<List<String>> groupAnagrams(String[] strs) {
        int n = strs.length;
        List<List<String>> res = new ArrayList<>();

        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            List<String> list = new ArrayList<>();
            if (!visited[i]) {
                HashMap<Character, Integer> freq = findFreq(strs[i]);
                list.add(strs[i]);
                visited[i] = true;

                for (int j = i + 1; j < n; j++) {
                    if (!visited[j] && isAnagram(freq, strs[j])) {
                        list.add(strs[j]);
                        visited[j] = true;
                    }
                }
            }
            if (!list.isEmpty())
                res.add(list);
        }

        return res;
    }

    private boolean isAnagram(HashMap<Character, Integer> freq, String s2) {

        return freq.equals(findFreq(s2));
    }

    private HashMap<Character, Integer> findFreq(String s) {
        HashMap<Character, Integer> freq = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            freq.put(s.charAt(i), freq.getOrDefault(s.charAt(i), 0) + 1);
        }
        return freq;
    }
}
