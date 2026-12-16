package greedy;

import java.util.ArrayList;
import java.util.List;

/**
 * Jump_Game_55
 * Source: https://leetcode.com/problems/jump-game/description/
 *
 * @author AaronWU
 * @created 2026/12/16 下午 11:05
 * @since JDK8.0
 */
public class Jump_Game_55 {
    public static void main(String[] args) {
        Jump_Game_55 r = new Jump_Game_55();
        Jump_Game_55.Solution s = r.new Solution();

        int[] nums1 = {2, 3, 1, 1, 4};
//        Output: true
//        System.out.println("reuslt:" + s.canJump(nums1));

//        int[] nums2 = {3, 2, 1, 0, 4};
        int[] nums2 = {0};
//        Output: false
        System.out.println("reuslt:" + s.canJump(nums2));
    }

    class Solution {

        /**
         * Runtime: 3 ms, Beats 44.98%
         * <p>
         * Time Complexity: O(N)
         * <p>
         * Space Complexity: O(1)
         */
        public boolean canJump(int[] nums) {

            int target = nums.length - 1;
            int pos = 0;

            for (int i = 0; i < nums.length; i++) {

                // 這樣寫是當一進來就踩到
                // 當初這樣寫是為了 [0] 進來就判斷，但實際上他跟上一輪的 if (pos >= target) 是共用的
                if (pos == target) return true;

                // 計算 pos，我要怎麼判斷 pos 是一定有接上
                // 如果當前 pos 跟 index 就不處理
                int start = i;
                int range = nums[i];
                if (start <= pos && pos <= start + range) {
                    pos = Math.max(pos, (start + range));
                }
                // 判斷是否到達 or 超過
                if (pos >= target) {
                    return true;
                }
            }

            return false;
        }

        /**
         * 簡化邏輯
         * <p>
         * 為了判斷是否有在其中 (start <= pos && pos <= start + range) 才更新 pos
         * -> 改成 先排除不合格，就可直接更新
         *
         * Runtime: 2 ms, Beats 98.72%
         * <p>
         * Time Complexity: O(N)
         * <p>
         * Space Complexity: O(1)
         */
        public boolean canJump_better(int[] nums) {

            int target = nums.length - 1;
            int pos = 0;

            for (int i = 0; i < nums.length; i++) {

                // 不合格，pos 如果追不到 index 就不能繼續往下
                if (i > pos) return false;

                // 計算 pos
                pos = Math.max(pos, (i + nums[i]));

                // 判斷是否到達 or 超過
                if (pos >= target) return true;

            }

            return false;
        }
    }
}