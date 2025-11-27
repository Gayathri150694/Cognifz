import java.util.*;

public class TicTacToe {
    static char[][] board = {
            {'1','2','3'},
            {'4','5','6'},
            {'7','8','9'}
    };
    static char player = 'X';

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int moves = 0;
        printBoard();

        while (true) {
            int choice = sc.nextInt();
            int r = (choice - 1) / 3;
            int c = (choice - 1) % 3;

            if (board[r][c] == 'X' || board[r][c] == 'O') {
                System.out.println("Invalid move");
                continue;
            }

            board[r][c] = player;
            moves++;
            printBoard();

            if (winner()) {
                System.out.println("Winner: " + player);
                break;
            }

            if (moves == 9) {
                System.out.println("Draw");
                break;
            }

            player = (player == 'X') ? 'O' : 'X';
            System.out.println("Player " + player + "'s turn:");
        }
    }

    static boolean winner() {
        return line(0,0,0,1,0,2) ||
               line(1,0,1,1,1,2) ||
               line(2,0,2,1,2,2) ||
               line(0,0,1,0,2,0) ||
               line(0,1,1,1,2,1) ||
               line(0,2,1,2,2,2) ||
               line(0,0,1,1,2,2) ||
               line(0,2,1,1,2,0);
    }

    static boolean line(int r1,int c1,int r2,int c2,int r3,int c3){
        return board[r1][c1] == board[r2][c2] &&
               board[r2][c2] == board[r3][c3];
    }

    static void printBoard() {
        System.out.println();
        for (char[] row : board) {
            for (char c : row) System.out.print(c + " ");
            System.out.println();
        }
        System.out.println();
    }
}
