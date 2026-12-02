# First 50 LeetCode Problems

Progress: 10/50 solution files

## Topics Coverage
- [ ] Arrays and Hashing (10/12)
- [ ] Two Pointers (0/8)
- [ ] Sliding Window (0/6)
- [ ] Stack (0/5)
- [ ] Binary Search (0/6)
- [ ] Linked List (0/6)
- [ ] Trees (0/7)

## Strategy
1. Do problems in order by topic
2. If stuck after 30 mins, look at hints
3. Always implement a second time from memory
4. Track time complexity and space complexity

## Notes
- Focus on understanding patterns, not memorizing solutions
- Review previous problems before moving to next topic

## Verification

Run `bash scripts/verify.sh` from the repository root with JDK 17 or newer. It compiles every Java solution into a temporary directory and runs edge cases plus 1,000 deterministic randomized comparisons for duplicates, top-k frequencies, disappeared numbers and Sudoku.

## Optimization notes

- Problem 217: expected linear-time hash-set membership is already the appropriate time bound; sorting costs O(n log n) and modifies the input unless copied.
- Problem 347: frequency buckets replace repeated maximum scans for expected O(n) time and O(n) space. Output order is unspecified, including ties.
- Problem 448: sign marking uses O(1) auxiliary space, excluding the result; a final pass restores the positive input values.
- Problem 36: three arrays of nine integer masks replace 27 sets. This reduces allocations; no measured speedup is claimed.
- Problem 49: the existing frequency-count signature is correct. Arrays must use content-based keys (the existing `Arrays.toString` representation), since raw Java arrays compare by identity. The source now has a `.java` extension so verification actually compiles it. Related count-signature practice includes Problem 242; presence masks in Problem 36 are useful when counts are unnecessary.
