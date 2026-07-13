class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            // Check i-th row and i-th column
            if (!isValidRow(board, i) || !isValidCol(board, i)) {
                return false;
            }
        }
        
        // Check all nine 3x3 subgrids
        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {
                if (!isValidBox(board, row, col)) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    private boolean isValidRow(char[][] board, int row) {
        boolean[] seen = new boolean[10];
        for (int i = 0; i < 9; i++) {
            char ch = board[row][i];
            if (ch == '.') continue;
            
            int val = ch - '0'; // Converts '5' to integer 5
            if (seen[val]) return false;
            seen[val] = true;
        }
        return true;
    }
    
    private boolean isValidCol(char[][] board, int col) {
        boolean[] seen = new boolean[10];
        for (int i = 0; i < 9; i++) {
            char ch = board[i][col];
            if (ch == '.') continue;
            
            int val = ch - '0';
            if (seen[val]) return false;
            seen[val] = true;
        }
        return true;
    }
    
    private boolean isValidBox(char[][] board, int startRow, int startCol) {
        boolean[] seen = new boolean[10];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                char ch = board[startRow + i][startCol + j];
                if (ch == '.') continue;
                
                int val = ch - '0';
                if (seen[val]) return false;
                seen[val] = true;
            }
        }
        return true;
    }
}