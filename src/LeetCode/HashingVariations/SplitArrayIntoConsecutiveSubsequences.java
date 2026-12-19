package LeetCode.HashingVariations;

import java.util.HashMap;

/*
https://leetcode.com/problems/split-array-into-consecutive-subsequences/description/
 */
public class SplitArrayIntoConsecutiveSubsequences {
    public boolean isPossible(int[] nums) {

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        HashMap<Integer, Integer> seq = new HashMap<>();

        for (int num : nums) {
            if (freq.get(num) == 0) {
                continue;
            }

            freq.put(num, freq.get(num) - 1);

            if (seq.getOrDefault(num - 1, 0) > 0) {

                seq.put(num - 1, seq.get(num - 1) - 1);

                seq.put(num, seq.getOrDefault(num, 0) + 1);
            }

            else if (freq.getOrDefault(num + 1, 0) > 0 &&
                    freq.getOrDefault(num + 2, 0) > 0) {

                freq.put(num + 1, freq.get(num + 1) - 1);
                freq.put(num + 2, freq.get(num + 2) - 1);

                seq.put(num + 2, seq.getOrDefault(num + 2, 0) + 1);
            }

            else {
                return false;
            }
        }

        return true;
    }
}
