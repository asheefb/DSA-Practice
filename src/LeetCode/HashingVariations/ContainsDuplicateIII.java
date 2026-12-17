package LeetCode.HashingVariations;

import java.util.HashMap;
import java.util.TreeSet;

/*
https://leetcode.com/problems/contains-duplicate-iii/description/
 */
public class ContainsDuplicateIII {

    public boolean containsNearbyAlmostDuplicate2(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> tree = new TreeSet<>();
        HashMap<Long, Integer> freq = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            if (i > indexDiff) {
                long expired = nums[i - indexDiff - 1];

                if (freq.get(expired) > 1) {
                    freq.put(expired, freq.get(expired) - 1);
                } else {
                    freq.remove(expired);
                    tree.remove(expired);
                }
            }

            long cur = nums[i];
            long start = cur - valueDiff;
            long end = cur + valueDiff;

            Long cand = tree.ceiling(start);

            if (cand != null && cand <= end)
                return true;

            tree.add(cur);
            freq.put(cur, freq.getOrDefault(cur, 0) + 1);
        }

        return false;
    }

    //using only tree set
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Integer> tree = new TreeSet<>();

        for (int i = 0; i < nums.length; i++) {

            if (tree.isEmpty())
                tree.add(nums[i]);
            else {
                // it will happen when i out of index
                if (i > indexDiff)
                    tree.remove(nums[i - indexDiff - 1]);

                int start = nums[i] - valueDiff;
                int end = nums[i] + valueDiff;

                Integer cand = tree.ceiling(start);

                if (cand != null && cand <= end)
                    return true;
                else
                    tree.add(nums[i]);
            }
        }
        return false;
    }
}
