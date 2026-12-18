import java.util.*;

/**
 * 【题目】前 K 个高频元素（Top K Frequent Elements，LeetCode 347）
 * 【要解决】给定整数数组，返回出现频率最高的 k 个元素（顺序可不唯一）。
 * 【思路关键词】HashMap 统计频次 + 大小为 k 的小顶堆；k 需 clamp 到不同数字个数。
 */
public class TopKFrequentPractice {

    public int[] topKFrequent(int[] nums, int k) {
        // 1. 边界检查：nums 为 null/空，或 k <= 0
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }

        // 2. 用 HashMap 统计每个数字的出现次数
        HashMap<Integer, Integer> scanMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            scanMap.put(nums[i], scanMap.getOrDefault(nums[i], 0) + 1);
        }

        // k 不能超过不同数字的个数，否则堆里不够元素 / poll 出 null
        k = Math.min(k, scanMap.size());
        int[] result = new int[k];

        // 3. 用按次数排序的小顶堆，大小不超过 k（Integer.compare 避免相减溢出）
        PriorityQueue<Integer> heap = new PriorityQueue<>(
            (a, b) -> Integer.compare(scanMap.get(a), scanMap.get(b))
        );
        for (Map.Entry<Integer, Integer> entry : scanMap.entrySet()) {
            heap.offer(entry.getKey());
            while (heap.size() > k) {
                heap.poll();
            }
        }

        // 4. 把堆里的元素取出放到结果数组并返回
        for (int i = 0; i < k; i++) {
            result[i] = heap.poll();
        }
        return result;
    }

    public static void main(String[] args) {
        TopKFrequentPractice sol = new TopKFrequentPractice();
        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2))); // 期望包含 1 和 2
        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1}, 1)));                // 期望 [1]
        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{}, 2)));                 // 期望 []
    }
}
