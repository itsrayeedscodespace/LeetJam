import java.util.*;

/** Deterministic examples and randomized checks against independent reference implementations. */
public class OptimizationChecks {
    private static void check(boolean value, String message) {
        if (!value) throw new AssertionError(message);
    }
    private static boolean referenceSudoku(char[][] board) {
        Set<String> seen = new HashSet<>();
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char v = board[r][c];
                if (v == '.') continue;
                if (!seen.add("row" + r + v) || !seen.add("col" + c + v)
                        || !seen.add("box" + r / 3 + ":" + c / 3 + v)) return false;
            }
        }
        return true;
    }
    private static void checkTopK(int[] input, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int n : input) counts.merge(n, 1, Integer::sum);
        int[] result = new Problem347Rayeed().topKFrequent(input, k);
        Set<Integer> chosen = new HashSet<>();
        for (int n : result) check(counts.containsKey(n) && chosen.add(n), "top-k distinct membership");
        check(result.length == k, "top-k length");
        for (int in : chosen) for (int out : counts.keySet()) {
            if (!chosen.contains(out)) check(counts.get(in) >= counts.get(out), "top-k frequency ordering");
        }
    }
    private static void checkAnagrams(String[] words) {
        List<List<String>> result = new Problem49Rayeed().groupAnagrams(words);
        Map<String, Integer> expected = new HashMap<>();
        for (String word : words) expected.merge(word, 1, Integer::sum);
        Map<String, Integer> actual = new HashMap<>();
        Set<String> keys = new HashSet<>();
        for (List<String> group : result) {
            check(!group.isEmpty(), "nonempty anagram groups");
            String groupKey = null;
            for (String word : group) {
                char[] chars = word.toCharArray(); Arrays.sort(chars);
                String key = new String(chars);
                if (groupKey == null) groupKey = key;
                check(groupKey.equals(key), "anagram membership");
                actual.merge(word, 1, Integer::sum);
            }
            check(keys.add(groupKey), "anagrams kept together");
        }
        check(expected.equals(actual), "all words preserved, including duplicates");
    }
    public static void main(String[] args) {
        Random random = new Random(20261202);
        check(!new Problem217Rayeed().containsDuplicate(new int[0]), "empty duplicate input");
        check(new Problem217Rayeed().containsDuplicate(new int[]{Integer.MIN_VALUE, 1, Integer.MIN_VALUE}), "negative duplicate");
        checkTopK(new int[0], 0);
        checkTopK(new int[]{1, 1, 1, 2, 2, 3}, 2);
        checkAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat", "", "", "aaaaaaaaaaaab", "abbbbbbbbbbbb"});
        checkAnagrams(new String[0]);
        char[][] empty = new char[9][9];
        for (char[] row : empty) Arrays.fill(row, '.');
        check(new Problem36Rayeed().isValidSudoku(empty), "empty sudoku");
        for (int trial = 0; trial < 1000; trial++) {
            int n = random.nextInt(120);
            int[] input = new int[n]; Set<Integer> distinct = new HashSet<>();
            for (int i = 0; i < n; i++) { input[i] = random.nextInt(41) - 20; distinct.add(input[i]); }
            int[] before = input.clone();
            check(new Problem217Rayeed().containsDuplicate(input) == (distinct.size() < n), "duplicate reference");
            check(Arrays.equals(input, before), "duplicate input preserved");
            checkTopK(input, random.nextInt(distinct.size() + 1));
            int[] ranged = new int[n]; boolean[] seen = new boolean[n + 1];
            for (int i = 0; i < n; i++) { ranged[i] = random.nextInt(n) + 1; seen[ranged[i]] = true; }
            int[] original = ranged.clone(); List<Integer> missing = new ArrayList<>();
            for (int i = 1; i <= n; i++) if (!seen[i]) missing.add(i);
            check(new Problem448Rayeed().findDisappearedNumbers(ranged).equals(missing), "missing values reference");
            check(Arrays.equals(original, ranged), "missing-values input restored");
            char[][] board = new char[9][9];
            for (int r = 0; r < 9; r++) for (int c = 0; c < 9; c++) {
                board[r][c] = random.nextInt(4) == 0 ? (char) ('1' + random.nextInt(9)) : '.';
            }
            check(new Problem36Rayeed().isValidSudoku(board) == referenceSudoku(board), "sudoku reference");
        }
        System.out.println("PASS: edge cases and 1,000 deterministic randomized checks for duplicates, top-k, missing values and Sudoku; anagram grouping checks");
    }
}
