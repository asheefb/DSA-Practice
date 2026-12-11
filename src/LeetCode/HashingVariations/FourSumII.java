package LeetCode.HashingVariations;

import java.util.HashMap;

/*
https://leetcode.com/problems/4sum-ii/description/
 */
public class FourSumII {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        int count = 0;

        int n = nums1.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int sum = nums1[i] + nums2[j];

                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int target = -(nums3[i] + nums4[j]);

                if (map.containsKey(target))
                    count += map.get(target);
            }
        }
        return count;
    }
}
