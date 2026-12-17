package LeetCode.HashingVariations;

import java.util.*;
import java.util.stream.Collectors;

/*
https://leetcode.com/problems/sort-characters-by-frequency/description/
 */
public class SortCharactersByFrequency {

    public String frequencySort2(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (Character ch : s.toCharArray())
            map.put(ch, map.getOrDefault(ch, 0) + 1);

        List<Map.Entry<Character, Integer>> list = new ArrayList<>(map.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        StringBuilder res = new StringBuilder();

        for (Map.Entry<Character, Integer> mp : list)
            res.append(String.valueOf(mp.getKey()).repeat(mp.getValue()));

        return res.toString();
    }

    // with streams
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (Character ch : s.toCharArray())
            map.put(ch, map.getOrDefault(ch, 0) + 1);


        Map<Character, Integer> sortedMap = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new));
        StringBuilder res = new StringBuilder();

        for (Map.Entry<Character, Integer> entry : sortedMap.entrySet()) {
            res.append(String.valueOf(entry.getKey()).repeat(entry.getValue()));
        }
        return res.toString();
    }
}
