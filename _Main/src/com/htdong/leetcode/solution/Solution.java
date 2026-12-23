package com.htdong.leetcode.solution;

import java.util.Map;
import java.util.TreeMap;

import com.htdong.algorithm.Base;

/**
 * @author htdong
 * @date 2019年11月7日 下午4:56:49
 */
public class Solution extends Base {

    public int minDeletion(String s, int k) {
        TreeMap<Character, Integer> map = new TreeMap<>();
        for (int i = 0; i < s.length(); ++i) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }
        int ans = 0;
        while (map.size() > k) {
            char c = map.firstKey();
            int v = map.firstEntry().getValue();
            for (Map.Entry<Character, Integer> iter : map.entrySet()) {
                if (iter.getValue() < v) {
                    v = iter.getValue();
                    c = iter.getKey();
                }
            }
            map.remove(c);
            ans += v;
        }
        return ans;
    }

    public int calculateScore(String w, String chars, int[] limits) {
        TreeMap<Character, Integer> map = new TreeMap<>();
        for (int i = 0; i < chars.length(); ++i) {
            map.put(chars.charAt(i), limits[i]);
        }
        int ans = 0;
        for (int i = 0; i < w.length(); ++i) {
            if (map.getOrDefault(w.charAt(i), 0) > 0) {
                ++ans;
                map.put(w.charAt(i), map.getOrDefault(w.charAt(i), 0) - 1);
            }
        }
        return ans;
    }
}