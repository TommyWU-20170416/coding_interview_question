package intervals;

import java.util.Arrays;
import java.util.Comparator;

/**
 * 452.https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/description/
 * <p>
 * <p>
 * Constraints:
 * - 1 <= points.length <= 10^5
 * - points[i].length == 2
 * - 2^31 <= x.start < x.end <= 2^31 - 1
 */
public class Minimum_Number_Of_Arrows_To_Burst_Balloons_452 {
    public static void main(String[] args) {
        Minimum_Number_Of_Arrows_To_Burst_Balloons_452 r = new Minimum_Number_Of_Arrows_To_Burst_Balloons_452();
        Minimum_Number_Of_Arrows_To_Burst_Balloons_452.Solution s = r.new Solution();

        int[][] points1 = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        int result1 = s.findMinArrowShots(points1);
        System.out.println("reuslt:" + result1); // 2
        System.out.println("reuslt:" + s.findMinArrowShots_better(points1)); // 2

        int[][] points2 = {{1, 2}, {3, 4}, {5, 6}, {7, 8}};
        int result2 = s.findMinArrowShots(points2);
        System.out.println("reuslt:" + result2); // 4
        System.out.println("reuslt:" + s.findMinArrowShots_better(points2)); // 4

    }

    class Solution {

        /**
         * - 時間複雜度：O(n log n)（排序為主）
         * <p>
         * - 空間複雜度：O(1)（不計排序的額外空間）
         * <p>
         * 算是貪婪寫法，先進到某個狀態，這個狀態向下延伸
         *
         * @param points
         * @return
         */
        public int findMinArrowShots(int[][] points) {
            int i = 0, arrowPosition = 0, result = 0, len = points.length;

            Arrays.sort(points, Comparator.comparingInt(a -> a[1]));

            while (i < len) {

                arrowPosition = points[i++][1];
                result++;

                while (i < len && points[i][0] <= arrowPosition) {
                    i++;
                }
            }
            return result;
        }

        /**
         * - 時間複雜度：O(n log n)（排序為主）
         * <p>
         * - 空間複雜度：O(1)（不計排序的額外空間）
         * <p>
         * 比較優雅的寫法，把 arrow 從最小位置開始，遇到沒有次破的氣球才要 + 1 會比上面更直覺一點，只是更換那邊要想一下
         *
         * @param points
         * @return
         */
        public int findMinArrowShots_better(int[][] points) {

            Arrays.sort(points, Comparator.comparingInt(a -> a[1]));

            int arrows = 0, arrowPosition = Integer.MIN_VALUE;

            for (int[] point : points) {

                // Q: 什麼情境會讓 arrow 增加
                // A: 已經排除掉破掉的氣球後，全新的一批
                if (arrowPosition < point[0]) {
                    arrows++;
                    arrowPosition = point[1];
                }
            }
            return arrows;
        }
    }
}
