package com.htdong.leetcode.solution;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author htdong
 * @date 2018年4月8日 下午2:36:19
 */
public class LeetCode {

    public static void main(String[] args) throws Exception {
        long t1 = System.currentTimeMillis();
        List<List<Integer>> c = new ArrayList<>();
        c.add(Arrays.asList(1, 3, 5));
        c.add(Arrays.asList(4, 1, 1));
        c.add(Arrays.asList(1, 5, 3));
        System.out.println(new Solution().connectTwoGroups(c));
        System.out.println("time = " + (System.currentTimeMillis() - t1));
    }
}