package LeetCode.HashingVariations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/*
https://leetcode.com/problems/insert-delete-getrandom-o1/description/
 */
public class InsertDeleteGetRandomO1 {

    HashMap<Integer, Integer> map = new HashMap<>();
    ArrayList<Integer> list = new ArrayList<>();

    public InsertDeleteGetRandomO1() {

    }

    public boolean insert(int val) {
        if (!map.containsKey(val)) {
            map.put(val, list.size());
            list.add(val);
            return true;
        }
        return false;
    }

    public boolean remove(int val) {
        if (map.containsKey(val)) {
            int curIdx = map.get(val);
            int lastEle = list.get(list.size() - 1);
            int lastIdx = map.get(lastEle);

            list.set(curIdx, lastEle);
            map.put(lastEle, curIdx);

            list.remove(lastIdx);
            map.remove(val);
            return true;
        }
        return false;
    }

    public int getRandom() {
        Random random = new Random();
        return list.get(random.nextInt(list.size()));
    }


/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */
}
