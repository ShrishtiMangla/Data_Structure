package backtracing;

public class maxKnights {

    static int max = -1;

    private static boolean isSafe(char[][] grid, int row, int col) {
        int i,j;
        int n = grid.length;

        //up left
        i = row-2;
        j = col-1;
        if(i>=0 && j>=0 && grid[i][j]=='k') return false;

        //up right
        i = row-2;
        j = col+1;
        if(i>=0 && j<n && grid[i][j]=='k') return false;

        //down left
        i = row+2;
        j = col-1;
        if(i<n && j>=0 && grid[i][j]=='k') return false;

        //down right
        i = row+2;
        j = col+1;
        if(i<n && j<n && grid[i][j]=='k') return false;

        //left up
        i = row-1;
        j = col+2;
        if(i>=0 && j<n && grid[i][j]=='k') return false;

        //left down
        i = row+1;
        j = col+2;
        if(i<n && j<n && grid[i][j]=='k') return false;

        //right up
        i = row-1;
        j = col-2;
        if(i>=0 && j>=0 && grid[i][j]=='k') return false;

        //right down
        i = row+1;
        j = col-2;
        if(i<n && j>=0 && grid[i][j]=='k') return false;

        return true;
    }

    private static void nKnight(char[][] grid, int row, int col , int num) {
        int n = grid.length;

        if (row == n) {
            max = Math.max(max, num);

            return ;
        }

        int nextRow = col == n - 1 ? row + 1 : row;
        int nextCol = col == n - 1 ? 0 : col + 1;

        // Try placing knight
        if (isSafe(grid, row, col)) {
            grid[row][col] = 'k';
            nKnight(grid, nextRow, nextCol, num + 1);
            grid[row][col] = 'X';
        }

            // Try without placing knight
            nKnight(grid, nextRow, nextCol, num);
        
    }


    public static void main(String[] args) {
        int n=3;
        char[][] grid = new char[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                grid[i][j]= 'X';
            }
        }
         nKnight(grid ,0,0 ,0 );
        System.out.println(max);
    }




}
