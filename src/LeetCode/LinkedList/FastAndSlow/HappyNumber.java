package LeetCode.LinkedList.FastAndSlow;

import java.util.HashSet;
import java.util.Set;

/*
https://leetcode.com/problems/happy-number/description/
 */
public class HappyNumber {

    public boolean isHappy2(int n) {

        int slow = n, fast = n;

        while (fast != 1) {
            slow = sumOfdigits(slow);
            fast = sumOfdigits(fast);
            fast = sumOfdigits(fast);

            if (slow == fast && slow != 1)
                return false;
        }

        return true;
    }

    public boolean isHappy(int n) {

        Set<Integer> set = new HashSet<>();

        while (n != 1) {
            if (set.contains(n))
                return false;
            set.add(n);
            n = sumOfdigits(n);

        }

        return true;
    }

    private int sumOfdigits(int n) {
        int sum = 0;
        while (n != 0) {
            int d = power(n % 10);
            sum += d;
            n = n / 10;
        }

        return sum;
    }

    private int power(int n) {
        return (int) Math.pow(n, 2);
    }
}
