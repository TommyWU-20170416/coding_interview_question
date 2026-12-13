package intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Interval_List_Intersections_986
 * Source: https://leetcode.com/problems/interval-list-intersections/description/
 *
 * @author AaronWU
 * @created 2026/12/13 下午 04:23
 * @since JDK8.0
 */
public class Interval_List_Intersections_986 {
    public static void main(String[] args) {
        Interval_List_Intersections_986 r = new Interval_List_Intersections_986();
        Interval_List_Intersections_986.Solution s = r.new Solution();

        int[][] firstList1 = {{0, 2}, {5, 10}, {13, 23}, {24, 25}};
        int[][] secondList1 = {{1, 5}, {8, 12}, {15, 24}, {25, 26}};
        // Output: {{1,2}, {5,5}, {8,10}, {15,23}, {24,24}, {25,25}}
        System.out.println("reuslt:" + Arrays.deepToString(s.intervalIntersection(firstList1, secondList1)));

        int[][] firstList2 = {{1, 3}, {5, 9}};
        int[][] secondList2 = {};
        // Output: []
        System.out.println("reuslt:" + Arrays.deepToString(s.intervalIntersection(firstList2, secondList2)));
    }


    class Solution {
        public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {

            List<int[]> result = new ArrayList<>();
            int i = 0;
            int j = 0;

            while (i < firstList.length && j < secondList.length) {

                // 取交集
                // [A_start, B_start] 找最大 => start
                // [A_end,   B_end]   找最小 => end
                // start <= end 代表有交集，如果不好想，就想成 start > end 代表什麼
                int start = Math.max(firstList[i][0], secondList[j][0]);
                int end = Math.min(firstList[i][1], secondList[j][1]);
                if (start <= end) {
                    result.add(new int[]{start, end});
                }

                // 由於使用 two pointer 要有前進的理由
                // 這邊找出誰的 end 先結束，就代表處理完成，所以可以前進
                // 如果 firstList[i][1] = secondList[j][1] 就是兩邊都處理完，都可以前進，不會影響本題答案
                if (firstList[i][1] < secondList[j][1]) {
                    i++;
                } else {
                    j++;
                }
            }
            return result.toArray(new int[result.size()][]);
        }
    }
}