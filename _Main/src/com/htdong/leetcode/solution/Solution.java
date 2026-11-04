package com.htdong.leetcode.solution;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import com.htdong.algorithm.Base;

/**
 * @author htdong
 * @date 2019年11月7日 下午4:56:49
 */
public class Solution extends Base {

    public int[] rearrangeArray(int[] s) {
        int n = s.length;
        int[] a = new int[n];
        int la = 0;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int i = 0; i < n; ++i) {
            map.put(s[i], map.getOrDefault(s[i], 0) + 1);
        }
        while (!map.isEmpty()) {
            for (Iterator<Map.Entry<Integer, Integer>> iter = map.entrySet().iterator(); iter.hasNext();) {
                Map.Entry<Integer, Integer> entry = iter.next();
                a[la++] = entry.getKey();
                if (entry.getValue() > 1) {
                    entry.setValue(entry.getValue() - 1);
                } else {
                    iter.remove();
                }
            }
        }
        return a;
    }

    public int[] getSumAbsoluteDifferences(int[] a) {
        int n = a.length;
        int[] b = new int[n + 1];
        for (int i = 1; i <= n; ++i) {
            b[i] = b[i - 1] + a[i - 1];
        }
        int sum = b[n];
        int[] c = new int[n];
        for (int i = 0; i < n; ++i) {
            c[i] = a[i] * (i + 1) - b[i + 1] + (sum - b[i + 1]) - a[i] * (n - i - 1);
        }
        return c;
    }
}