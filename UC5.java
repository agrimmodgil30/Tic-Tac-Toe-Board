public class TicTacToe {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

   
    public static void main(String[] args) {
        System.out.println(isValidMove(1, 1));  // true  - in bounds, cell empty
        System.out.println(isValidMove(3, 3));  // false - out of bounds
        System.out.println(isValidMove(-1, 0)); // false - out of bounds

        
        board[1][1] = 'X';
        System.out.println(isValidMove(1, 1));  // false - cell taken
    }

    static boolean isValidMove(int row, int col) {
        // Check boundary: row and column must both be in range 0–2
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check cell is empty (represented by '-')
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }
}