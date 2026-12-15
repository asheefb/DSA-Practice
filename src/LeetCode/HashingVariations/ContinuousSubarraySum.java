package LeetCode.HashingVariations;

import java.util.HashMap;

/*
https://leetcode.com/problems/continuous-subarray-sum/description/
 */
public class ContinuousSubarraySum {

    // both are same
    public boolean checkSubarraySum2(int[] nums, int k) {
        int n = nums.length, sum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        for (int i = 0; i < n; i++) {
            sum += nums[i];
            int rem = sum % k;

            if (map.containsKey(rem)) {
                if (i - map.get(rem) >= 2)
                    return true;
            } else
                map.put(rem, i);
        }
        return false;
    }


    public boolean checkSubarraySum(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int[] prefix = new int[n];
        prefix[0] = nums[0];

        for (int i = 1; i < n; i++)
            prefix[i] = prefix[i - 1] + nums[i];

        for (int i = 0; i < n; i++) {
            int rem = prefix[i] / k;

            if (map.containsKey(rem)) {
                if (i - map.get(rem) >= 2)
                    return true;
            } else
                map.put(rem, i);
        }
        return false;
    }


}
