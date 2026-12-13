package LeetCode.HashingVariations;

import java.util.HashMap;

/*
https://leetcode.com/problems/contiguous-array/description/
 */
public class ContiguousArray {

    public int findMaxLength(int[] nums) {
        int sum = 0, maxLength = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i] == 0 ? -1 : 1;

            if (map.containsKey(sum))
                maxLength = Math.max(maxLength, i - map.get(sum));
            else
                map.put(sum, i);
        }

        return maxLength;
    }
}
