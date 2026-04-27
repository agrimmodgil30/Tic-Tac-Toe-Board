import java.util.Random;


public class TicTacToe {

    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    public static void main(String[] args) {
        tossAndAssignSymbols();
        displayTossResult();
    }

    
    static void tossAndAssignSymbols() {
        Random random = new Random();
        int toss = random.nextInt(2); // 0 = human wins toss, 1 = computer wins toss

        if (toss == 0) {
            // Human wins the toss → gets X (first player)
            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            // Computer wins the toss → gets X (first player)
            isHumanTurn = false;
            computerSymbol = 'X';
            humanSymbol = 'O';
        }
    }

    static void displayTossResult() {
        if (isHumanTurn) {
            System.out.println("Toss Result: Human goes first!");
        } else {
            System.out.println("Toss Result: Computer goes first!");
        }

        System.out.println("Human Symbol   : " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }
}