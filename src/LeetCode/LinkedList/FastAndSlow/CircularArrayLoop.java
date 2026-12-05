package LeetCode.LinkedList.FastAndSlow;

/*
https://leetcode.com/problems/circular-array-loop/
 */
public class CircularArrayLoop {
    public boolean circularArrayLoop(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            int slow = i;
            int fast = i;

            boolean forward = nums[i] > 0;

            while (true) {

                slow = nextIndex(nums, slow);

                if (nums[slow] > 0 != forward)
                    break;

                if (slow == nextIndex(nums, slow))
                    break;

                fast = nextIndex(nums, fast);

                if (nums[fast] > 0 != forward)
                    break;

                if (fast == nextIndex(nums, fast))
                    break;

                fast = nextIndex(nums, fast);

                if (nums[fast] > 0 != forward)
                    break;

                if (fast == nextIndex(nums, fast))
                    break;

                if (slow == fast)
                    return true;
            }
        }

        return false;
    }

    private int nextIndex(int[] nums, int current) {
        int n = nums.length;
        return ((current + nums[current]) % n + n) % n;
    }
}
