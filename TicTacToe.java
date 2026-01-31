import java.util.*;
public class TicTacToe{
    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();
    public static void main(String[] args) {
        char again;
        do {
            initBoard();
            startGame();
            System.out.print("Play again? (y/n): ");
            again = sc.next().toLowerCase().charAt(0);
        } while (again == 'y');
        if(again=='n'){ 
            System.out.println("Thanks for playing!");
        }
    }
    static void initBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }
    static void startGame() {
        while (true) {
            printBoard();
            playerMove();
            if (checkWin('X')) {
                printBoard();
                System.out.println("You win!");
                return;
            }
            if (isFull()) {
                printBoard();
                System.out.println("Draw!");
                return;
            }
            computerMove();
            if (checkWin('O')) {
                printBoard();
                System.out.println("Computer wins 🤖");
                return;
            }
            if (isFull()) {
                printBoard();
                System.out.println("Draw!");
                return;
            }
        }
    }
    static void printBoard() {
        System.out.println("\n-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }
    static void playerMove() {
        int r, c;
        while (true) {
            System.out.print("Enter row and column (0-2): ");
            r = sc.nextInt();
            c = sc.nextInt();
            if (r >= 0 && r < 3 && c >= 0 && c < 3 && board[r][c] == ' ') {
                board[r][c] = 'X';
                break;
            } else {
                System.out.println("Invalid or occupied cell!");
            }
        }
    }
    static void computerMove() {
        int r, c;
        do {
            r = rand.nextInt(3);
            c = rand.nextInt(3);
        } while (board[r][c] != ' ');
        board[r][c] = 'O';
        System.out.println("Computer played.");
    }
    static boolean checkWin(char p) {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == p && board[i][1] == p && board[i][2] == p) ||
                (board[0][i] == p && board[1][i] == p && board[2][i] == p))
                return true;
        }
        return (board[0][0] == p && board[1][1] == p && board[2][2] == p) ||
               (board[0][2] == p && board[1][1] == p && board[2][0] == p);
    }
    static boolean isFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;
        return true;
    }
}