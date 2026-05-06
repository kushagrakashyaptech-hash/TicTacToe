
public class TicTacToe {

    // 3x3 game board
    static char[][] board = new char[3][3];

    /**
     * Entry point of the program.
     * Places a sample move and prints the updated cell value.
     */
    public static void main(String[] args) {

        // Place X at row 0, column 0
        placeMove(0, 0, 'X');

        // Print updated value
        System.out.println(board[0][0]);
    }

    /**
     * Updates the board by placing the given symbol
     * at the specified row and column.
     *
     * Input: Row, Column, Symbol
     * Hint: Assume the move is already validated.
     */
    static void placeMove(int row, int col, char symbol) {

        // Update board position
        board[row][col] = symbol;
    }
}

