import java.util.HashMap;
import java.util.Map;

/**
 * 【题目】和为 K 的子数组（Subarray Sum Equals K，LeetCode 560）
 * 【要解决】统计有多少个连续子数组的元素之和等于 k（数组可含负数）。
 * 【思路关键词】前缀和 + HashMap 记每个前缀出现次数；先查 preSum-k 再更新 map。
 */
public class SubarraySumEqualsK {
    public int subarraySum(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int preSum = 0;
        int result = 0;
        Map<Integer, Integer> preSumMap = new HashMap<>();
        preSumMap.put(0, 1); // 还没开始时，前缀和 0 出现 1 次

        for (int i = 0; i < nums.length; i++) {
            preSum += nums[i];

            int target = preSum - k;
            result += preSumMap.getOrDefault(target, 0);

            preSumMap.put(preSum, preSumMap.getOrDefault(preSum, 0) + 1);
        }
        return result;
    }

    public static void main(String[] args) {
        SubarraySumEqualsK s = new SubarraySumEqualsK();
        System.out.println(s.subarraySum(new int[] {1, 1, 1}, 2)); // 期望 2
        System.out.println(s.subarraySum(new int[] {1, 2, 3}, 3)); // 期望 2
        System.out.println(s.subarraySum(new int[] {}, 3));       // 期望 0
        System.out.println(s.subarraySum(new int[] {1, -1, 1}, 1)); // 期望 3
    }
}
