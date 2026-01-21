import java.util.Scanner;

public class TicTacToe {
    static char[][] board = new char[5][5];
    static Scanner sc = new Scanner(System.in);
    static String player1, player2;
    public static void main(String[] args) {
        System.out.print("Enter Player 1 name: ");
        player1 = sc.nextLine();
        System.out.print("Enter Player 2 name: ");
        player2 = sc.nextLine();
        System.out.println("\nGame started between " 
                + player1 + " (X) and " + player2 + " (O)");
        System.out.println("Enter row and column number (0 to 4)\n");
        boolean playAgain;
        do {
            initializeBoard();
            playGame();

            System.out.print("\nDo you want to play again? (y/n): ");
            char choice = sc.next().toLowerCase().charAt(0);
            sc.nextLine(); 
            playAgain = (choice == 'y');

        } while (playAgain);

        System.out.println("Game Over. Thanks for playing!");
    }

    
    static void initializeBoard() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = ' ';
            }
        }
    }

    static void playGame() {
        char currentPlayer = 'X';
        int moves = 0;

        while (true) {
            printBoard();

            String currentName = 
                (currentPlayer == 'X') ? player1 : player2;

            System.out.println("\n" + currentName + "'s turn to play");

            int row, col;

            while (true) {
                System.out.print("Enter row and column: ");
                row = sc.nextInt();
                col = sc.nextInt();

                if (row < 0 || row > 4 || col < 0 || col > 4) {
                    System.out.println("Invalid input! Enter 0–4.");
                } else if (board[row][col] != ' ') {
                    System.out.println("Cell already occupied!");
                } else {
                    break;
                }
            }

            board[row][col] = currentPlayer;
            moves++;

            if (checkWinner(currentPlayer)) {
                printBoard();
                System.out.println("\n" + currentName + " wins!");
                break;
            }

            if (moves == 25) {
                printBoard();
                System.out.println("\n Game is a draw!");
                break;
            }

            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }


    static void printBoard() {
        System.out.println("\nCurrent Board:");
        System.out.print("   ");
        for (int i = 0; i < 5; i++) {
            System.out.print(i + "   ");
        }
        System.out.println();

        for (int i = 0; i < 5; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < 5; j++) {
                System.out.print(board[i][j]);
                if (j < 4) System.out.print(" | ");
            }
            System.out.println();
            if (i < 4) {
                System.out.println("  ---+---+---+---+---");
            }
        }
    }
    static boolean checkWinner(char player) {

        for (int i = 0; i < 5; i++) {
            boolean win = true;
            for (int j = 0; j < 5; j++) {
                if (board[i][j] != player) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        for (int j = 0; j < 5; j++) {
            boolean win = true;
            for (int i = 0; i < 5; i++) {
                if (board[i][j] != player) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        boolean win = true;
        for (int i = 0; i < 5; i++) {
            if (board[i][i] != player) {
                win = false;
                break;
            }
        }
        if (win) return true;

        win = true;
        for (int i = 0; i < 5; i++) {
            if (board[i][4 - i] != player) {
                win = false;
                break;
            }
        }

        return win;
    }
}
