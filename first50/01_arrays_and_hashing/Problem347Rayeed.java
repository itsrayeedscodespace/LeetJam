import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/** Frequency buckets give expected O(n) time and O(n) space. Ties may use any order. */
public class Problem347Rayeed {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> counts = new HashMap<>();
        for (int num : nums) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }
        if (k < 0 || k > counts.size()) {
            throw new IllegalArgumentException("k must not exceed the number of distinct values");
        }
        List<List<Integer>> buckets = new ArrayList<>(nums.length + 1);
        for (int i = 0; i <= nums.length; i++) {
            buckets.add(null);
        }
        for (var entry : counts.entrySet()) {
            int frequency = entry.getValue();
            if (buckets.get(frequency) == null) {
                buckets.set(frequency, new ArrayList<>());
            }
            buckets.get(frequency).add(entry.getKey());
        }
        int[] result = new int[k];
        int used = 0;
        for (int frequency = nums.length; frequency > 0 && used < k; frequency--) {
            if (buckets.get(frequency) == null) {
                continue;
            }
            for (int value : buckets.get(frequency)) {
                result[used++] = value;
                if (used == k) {
                    return result;
                }
            }
        }
        return result;
    }
}
