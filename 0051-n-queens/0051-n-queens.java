class Solution
{
    public List<List<String>> solveNQueens(int n)
    {
        List<List<String>> result = new ArrayList<>();

        char board[][] = new char[n][n];

        for(int i = 0; i < n; i++)
        {
            Arrays.fill(board[i], '.');
        }

        solve(0, board, result, n);

        return result;
    }

    void solve(int row, char board[][],
               List<List<String>> result, int n)
    {
        // Base condition
        if(row == n)
        {
            List<String> temp = new ArrayList<>();

            for(int i = 0; i < n; i++)
            {
                temp.add(new String(board[i]));
            }

            result.add(temp);
            return;
        }

        // Try placing queen in every column
        for(int col = 0; col < n; col++)
        {
            if(isSafe(board, row, col, n))
            {
                // Place queen
                board[row][col] = 'Q';

                // Move to next row
                solve(row + 1, board, result, n);

                // Backtrack
                board[row][col] = '.';
            }
        }
    }

    boolean isSafe(char board[][], int row, int col, int n)
    {
        // Check upper column
        for(int i = 0; i < row; i++)
        {
            if(board[i][col] == 'Q')
                return false;
        }

        // Check upper-left diagonal
        for(int i = row - 1, j = col - 1;
            i >= 0 && j >= 0; i--, j--)
        {
            if(board[i][j] == 'Q')
                return false;
        }

        // Check upper-right diagonal
        for(int i = row - 1, j = col + 1;
            i >= 0 && j < n; i--, j++)
        {
            if(board[i][j] == 'Q')
                return false;
        }

        return true;
    }
}
