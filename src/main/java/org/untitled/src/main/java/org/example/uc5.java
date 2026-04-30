package org.example;

public class uc5 {

    // Validate move method
    public static boolean isValidMove(char[][] board, int row, int col) {

        // Boundary check (0–2)
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println("UC5: Validate User Move\n");

        // Sample board
        char[][] board = {
                {'X', '-', 'O'},
                {'-', 'X', '-'},
                {'-', '-', 'O'}
        };

        int row = 1; // example input
        int col = 1;

        boolean valid = isValidMove(board, row, col);

        if (valid) {
            System.out.println("Move is valid. You can play here.");
        } else {
            System.out.println("Invalid move! Try another position.");
        }
    }
}
