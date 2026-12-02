import java.util.ArrayList;
import java.util.List;

/**
 * Input values are in [1, nums.length], as required by the problem.
 * Mark presence in place, collect missing positions, then restore the input.
 * O(n) time and O(1) auxiliary space, excluding the returned list.
 */
public class Problem448Rayeed {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        for (int value : nums) {
            int index = Math.abs(value) - 1;
            nums[index] = -Math.abs(nums[index]);
        }
        List<Integer> missing = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                missing.add(i + 1);
            }
            nums[i] = Math.abs(nums[i]);
        }
        return missing;
    }
}
