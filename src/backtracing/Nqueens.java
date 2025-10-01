package backtracing;

import java.util.ArrayList;

public class Nqueens {
    public static void queen (char[][] board , int row){
        int n = board.length;

        if (row==n){
            for (int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    System.out.print(board[i][j]);
                }
                System.out.println();
            }
            System.out.println();
            return;
        }

        for(int j=0; j<n ; j++){
            if(isSafe(board,row,j)){
                board[row][j]='Q';
                queen(board , row+1);
                board[row][j]='X';
            }
        }
    }

    private static boolean isSafe(char[][] board, int row, int col) {

        int n = board.length;

        // ✅ Case 1: Check all rows in the current column (vertical both ↑ ↓)
        for (int i = 0; i < n; i++) {
            if (board[i][col] == 'Q') return false;
        }

        // ✅ Case 2: Check all columns in the current row (horizontal both ← →)
        for (int j = 0; j < n; j++) {
            if (board[row][j] == 'Q') return false;
        }

        // ✅ Diagonal ↖ (Top-left)
        int i = row - 1, j = col - 1;
        while (i >= 0 && j >= 0) {
            if (board[i][j] == 'Q') return false;
            i--;
            j--;
        }

        // ✅ Diagonal ↘ (Bottom-right)
        i = row + 1; j = col + 1;
        while (i < n && j < n) {
            if (board[i][j] == 'Q') return false;
            i++;
            j++;
        }

        // ✅ Diagonal ↙ (Bottom-left)
        i = row + 1; j = col - 1;
        while (i < n && j >= 0) {
            if (board[i][j] == 'Q') return false;
            i++;
            j--;
        }

        // ✅ Diagonal ↗ (Top-right)
        i = row - 1; j = col + 1;
        while (i >= 0 && j < n) {
            if (board[i][j] == 'Q') return false;
            i--;
            j++;
        }

        return true; // No conflict
    }

    public static void main(String[] args) {
        int n=4;
        char[][] board= new char[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j]= 'X';
            }
        }
        queen(board,0);

    }

}
