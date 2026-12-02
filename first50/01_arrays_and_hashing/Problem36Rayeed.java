/**
 * Track digits in nine-bit row, column and box masks.
 * For a fixed 9x9 board, time and auxiliary space are both O(1).
 * The board is not modified; '.' represents an empty cell.
 */
public class Problem36Rayeed {
    public boolean isValidSudoku(char[][] board) {
        int[] rows = new int[9];
        int[] columns = new int[9];
        int[] boxes = new int[9];
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                char value = board[row][col];
                if (value == '.') {
                    continue;
                }
                int bit = 1 << (value - '1');
                int box = (row / 3) * 3 + col / 3;
                if (((rows[row] | columns[col] | boxes[box]) & bit) != 0) {
                    return false;
                }
                rows[row] |= bit;
                columns[col] |= bit;
                boxes[box] |= bit;
            }
        }
        return true;
    }
}
