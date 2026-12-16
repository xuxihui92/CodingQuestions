import java.util.HashMap;
import java.util.Map;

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
