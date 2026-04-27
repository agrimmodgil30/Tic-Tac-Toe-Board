
public class TicTacToe {

    static char[][] board = new char[3][3];

    
    public static void main(String[] args) {
        placeMove(row: 0, col: 0, symbol: 'X');
        System.out.println(board[0][0]);

       
        placeMove(0, 1, 'O');
        placeMove(1, 1, 'X');
        placeMove(2, 2, 'O');

       
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                char cell = board[r][c] == '\0' ? '-' : board[r][c];
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
   
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}