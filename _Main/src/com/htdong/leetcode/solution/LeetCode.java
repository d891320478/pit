package com.htdong.leetcode.solution;

/**
 * @author htdong
 * @date 2018年4月8日 下午2:36:19
 */
public class LeetCode {

    public static void main(String[] args) throws Exception {
        long t1 = System.currentTimeMillis();
        System.out.println(new Solution().minOperations(new int[] {1, 1, 4, 2, 3}, 5));
        System.out.println("time = " + (System.currentTimeMillis() - t1));
    }
}