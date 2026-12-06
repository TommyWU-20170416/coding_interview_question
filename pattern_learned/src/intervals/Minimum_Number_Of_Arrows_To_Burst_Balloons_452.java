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

        System.out.println("==== points1 ====");
        int[][] points1 = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        System.out.println("reuslt:" + s.findMinArrowShots(points1)); // 2
        System.out.println("reuslt:" + s.findMinArrowShots_better(points1)); // 2
        System.out.println("reuslt:" + s.findMinArrowShots_fast(points1)); // 2

        System.out.println("==== points2 ====");
        int[][] points2 = {{1, 2}, {3, 4}, {5, 6}, {7, 8}};
        System.out.println("reuslt:" + s.findMinArrowShots(points2)); // 4
        System.out.println("reuslt:" + s.findMinArrowShots_better(points2)); // 4
        System.out.println("reuslt:" + s.findMinArrowShots_fast(points2)); // 2

        System.out.println("==== points3 ====");
        int[][] points3 = {{-2147483648, 2147483647}};
        System.out.println("reuslt:" + s.findMinArrowShots(points3)); // 1
        System.out.println("reuslt:" + s.findMinArrowShots_better(points3)); // 1
        System.out.println("reuslt:" + s.findMinArrowShots_fast(points3)); // 1

        System.out.println("==== points4 ====");
        int[][] points4 = {{-2147483648, 2147483647}, {-2147483648, 2147483647}}; // 1
        System.out.println("reuslt:" + s.findMinArrowShots(points4)); // 1
        System.out.println("reuslt:" + s.findMinArrowShots_better(points4)); // 1
        System.out.println("reuslt:" + s.findMinArrowShots_fast(points4)); // 1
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
                if (arrows == 0 || arrowPosition < point[0]) {
                    arrows++;
                    arrowPosition = point[1];
                }
            }
            return arrows;
        }

        /**
         * 如果要在更快一點，就是
         */
        public int findMinArrowShots_fast(int[][] points) {

            if (points.length == 0) return 0;

            Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));

            int arrows = 1, arrowPos = points[0][1];

            for (int i = 1; i < points.length; i++) {

                // 要加 arrow 的情境
                if (arrowPos < points[i][0]) {
                    arrows++;
                    arrowPos = points[i][1];
                }
            }

            return arrows;
        }
    }
}
