package com.htdong.leetcode.solution;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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

    public int connectTwoGroups(List<List<Integer>> c) {
        int n = c.size();
        int m = c.get(0).size();
        int[][] dp = new int[n + 1][1 << m];
        for (int i = 0; i <= n; ++i) {
            for (int k = 0; k < (1 << m); ++k) {
                dp[i][k] = -1;
            }
        }
        for (int i = 0; i < m; ++i) {
            dp[1][1 << i] = c.get(0).get(i);
        }
        for (int i = 2; i <= n; ++i) {
            for (int j = 0; j < m; ++j) {
                for (int k = 0; k < (1 << m); ++k) {
                    if (dp[i - 1][k] != -1) {
                        if (dp[i][k | (1 << j)] == -1 || dp[i][k | (1 << j)] > dp[i - 1][k] + c.get(i - 1).get(j)) {
                            dp[i][k | (1 << j)] = dp[i - 1][k] + c.get(i - 1).get(j);
                        }
                    }
                }
            }
        }
        int ans = -1;
        int[] d = new int[m];
        for (int j = 0; j < m; ++j) {
            d[j] = -1;
            for (int i = 0; i < n; ++i) {
                if (d[j] == -1 || d[j] > c.get(i).get(j)) {
                    d[j] = c.get(i).get(j);
                }
            }
        }
        for (int i = 1; i < (1 << m); ++i) {
            int v = dp[n][i];
            if (v == -1) {
                continue;
            }
            for (int j = 0; j < m; ++j) {
                if (((1 << j) & i) == 0) {
                    v += d[j];
                }
            }
            if (ans == -1 || ans > v) {
                ans = v;
            }
        }
        return ans;
    }

    public int longestGoodSubsequence(int[] a) {
        int n = a.length;
        int[] dp = new int[n];
        dp[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; ++i) {
            dp[i] = 1;
            for (int j = 0; j < i; ++j) {
                if (Primes.isPrime(Math.abs(a[i] - a[j]))) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}