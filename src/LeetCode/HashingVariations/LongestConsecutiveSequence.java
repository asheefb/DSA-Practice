package LeetCode.HashingVariations;

import java.util.Arrays;
import java.util.HashSet;

/*
https://leetcode.com/problems/longest-consecutive-sequence/description/
 */
public class LongestConsecutiveSequence {

    public int longestConsecutive2(int[] nums) {
        int maxCount = 0;

        HashSet<Integer> set = new HashSet<>();
        for (int j : nums) {
            set.add(j);
        }

        for (int num : set) {
            int count = 1;
            if (!set.contains(num - 1)) {
                while (set.contains(num + count))
                    count++;
            }

            maxCount = Math.max(count, maxCount);
        }

        return maxCount;
    }

    // Restricted because of Sorting
    public int longestConsecutive(int[] nums) {
        int n = nums.length, count = 1, maxCount = 1;

        Arrays.sort(nums);

        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i - 1] + 1)
                count++;
            else if (nums[i] == nums[i - 1])
                continue;
            else
                count = 1;

            maxCount = Math.max(count, maxCount);
        }

        return maxCount;
    }
}
