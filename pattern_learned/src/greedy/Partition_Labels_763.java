package greedy;

import java.util.ArrayList;
import java.util.List;

/**
 * Partition_Labels
 * Source: https://leetcode.com/problems/partition-labels/description/
 *
 * @author AaronWU
 * @created 2026/12/14 下午 10:32
 * @since JDK8.0
 */
public class Partition_Labels_763 {
    public static void main(String[] args) {
        Partition_Labels_763 r = new Partition_Labels_763();
        Partition_Labels_763.Solution s = r.new Solution();

        String s1 = "ababcbacadefegdehijhklij";
//        Output: [9,7,8]
        System.out.println("reuslt:" + s.partitionLabels(s1));

        String s2 = "eccbbbbdec";
//        Output: [10]
        System.out.println("reuslt:" + s.partitionLabels(s2));
    }

    class Solution {

        /**
         * Runtime: 5 ms, Beats 87.23%
         * <p>
         * Time Complexity: O(N)
         * - Although we iterate through the string twice,
         * constant factors are ignored in Big-O notation.
         * <p>
         * Space Complexity: O(N)
         * - lastIndex: O(1), fixed-size array of 26 elements.
         * - result: O(N) in the worst case, when every character
         * forms its own partition.
         */
        public List<Integer> partitionLabels(String s) {

            // use array to store last show index
            int[] lastIndex = new int[26];

            // 找出每個字最後一次出現的位置
            for (int i = 0; i < s.length(); i++) {
                lastIndex[s.charAt(i) - 'a'] = i;
            }

            List<Integer> result = new ArrayList<>();
            // partition range
            int start = 0, end = 0;

            for (int i = 0; i < s.length(); i++) {

                end = Math.max(end, lastIndex[s.charAt(i) - 'a']);

                if (end == i) {
                    result.add(end - start + 1);
                    start = i + 1;
                }
            }

            return result;
        }
    }
}