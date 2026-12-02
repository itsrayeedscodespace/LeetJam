import java.util.HashSet;

/**
 * Expected O(n) time and O(n) space, without modifying the input.
 * Sorting would use O(n log n) time; it does not improve the time bound.
 */
class Problem217Rayeed {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }
}
