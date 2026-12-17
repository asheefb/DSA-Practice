package LeetCode.HashingVariations;

import java.util.TreeSet;

/*
https://leetcode.com/problems/contains-duplicate-iii/description/
 */
public class ContainsDuplicateIII {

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
