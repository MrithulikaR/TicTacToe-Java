import java.util.Scanner;

public class TicTacToe {
    private static final char EMPTY = ' ';
    private static final int SIZE = 3;
    private char[][] board = new char[SIZE][SIZE];
    private Scanner sc = new Scanner(System.in);

    public TicTacToe() {
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                board[i][j] = EMPTY;
    }

    public void start() {
        System.out.println("Tic-Tac-Toe");
        System.out.println("1) Two players");
        System.out.println("2) Play vs Computer (unbeatable)");
        System.out.print("Choose mode (1 or 2): ");
        int mode = Integer.parseInt(sc.nextLine().trim());
        if (mode == 1) twoPlayer();
        else vsComputer();
    }

    private void twoPlayer() {
        char current = 'X';
        while (true) {
            printBoard();
            playerMove(current);
            if (hasWon(current)) { printBoard(); System.out.println("Player " + current + " wins!"); break; }
            if (isBoardFull()) { printBoard(); System.out.println("Draw!"); break; }
            current = (current == 'X') ? 'O' : 'X';
        }
    }

    private void vsComputer() {
        System.out.print("Do you want to be X or O? (X goes first): ");
        char human = sc.nextLine().trim().toUpperCase().charAt(0);
        if (human != 'X' && human != 'O') human = 'X';
        char ai = (human == 'X') ? 'O' : 'X';
        char current = 'X';

        while (true) {
            printBoard();
            if (current == human) {
                playerMove(human);
            } else {
                System.out.println("Computer (" + ai + ") is thinking...");
                int[] best = findBestMove(ai, human);
                board[best[0]][best[1]] = ai;
            }

            if (hasWon(current)) {
                printBoard();
                System.out.println((current == human) ? "You (" + human + ") win!" : "Computer (" + ai + ") wins!");
                break;
            }
            if (isBoardFull()) {
                printBoard();
                System.out.println("Draw!");
                break;
            }
            current = (current == 'X') ? 'O' : 'X';
        }
    }

    private void printBoard() {
        System.out.println();
        System.out.println("  1 2 3");
        for (int i = 0; i < SIZE; i++) {
            System.out.print((i+1) + " ");
            for (int j = 0; j < SIZE; j++) {
                System.out.print(board[i][j] == EMPTY ? "-" : board[i][j]);
                if (j < SIZE-1) System.out.print("|");
            }
            System.out.println();
            if (i < SIZE-1) System.out.println("  -----");
        }
        System.out.println();
    }

    private void playerMove(char player) {
        int row, col;
        while (true) {
            System.out.print("Player " + player + " enter row(1-3) and column(1-3), space separated: ");
            String[] parts = sc.nextLine().trim().split("\\s+");
            if (parts.length != 2) { System.out.println("Invalid input."); continue; }
            try {
                row = Integer.parseInt(parts[0]) - 1;
                col = Integer.parseInt(parts[1]) - 1;
            } catch (NumberFormatException e) { System.out.println("Invalid numbers."); continue; }
            if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) System.out.println("Out of range.");
            else if (board[row][col] != EMPTY) System.out.println("Taken.");
            else { board[row][col] = player; break; }
        }
    }

    private boolean hasWon(char p) {
        for (int i = 0; i < SIZE; i++) {
            if (board[i][0]==p && board[i][1]==p && board[i][2]==p) return true;
            if (board[0][i]==p && board[1][i]==p && board[2][i]==p) return true;
        }
        if (board[0][0]==p && board[1][1]==p && board[2][2]==p) return true;
        if (board[0][2]==p && board[1][1]==p && board[2][0]==p) return true;
        return false;
    }

    private boolean isBoardFull() {
        for (int i=0;i<SIZE;i++) for (int j=0;j<SIZE;j++) if (board[i][j]==EMPTY) return false;
        return true;
    }

    // Minimax-based best move for AI
    private int[] findBestMove(char ai, char human) {
        int bestVal = Integer.MIN_VALUE;
        int[] bestMove = {-1, -1};
        for (int i=0;i<SIZE;i++) {
            for (int j=0;j<SIZE;j++) {
                if (board[i][j] == EMPTY) {
                    board[i][j] = ai;
                    int moveVal = minimax(0, false, ai, human);
                    board[i][j] = EMPTY;
                    if (moveVal > bestVal) {
                        bestVal = moveVal;
                        bestMove[0] = i;
                        bestMove[1] = j;
                    }
                }
            }
        }
        return bestMove;
    }

    private int minimax(int depth, boolean isMax, char ai, char human) {
        if (hasWon(ai)) return 10 - depth;
        if (hasWon(human)) return depth - 10;
        if (isBoardFull()) return 0;

        if (isMax) {
            int best = Integer.MIN_VALUE;
            for (int i=0;i<SIZE;i++) for (int j=0;j<SIZE;j++) {
                if (board[i][j] == EMPTY) {
                    board[i][j] = ai;
                    best = Math.max(best, minimax(depth+1, !isMax, ai, human));
                    board[i][j] = EMPTY;
                }
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int i=0;i<SIZE;i++) for (int j=0;j<SIZE;j++) {
                if (board[i][j] == EMPTY) {
                    board[i][j] = human;
                    best = Math.min(best, minimax(depth+1, !isMax, ai, human));
                    board[i][j] = EMPTY;
                }
            }
            return best;
        }
    }

    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.start();
    }
}
