package org.example;

import java.util.Random;

public class uc2 {

    public static void main(String[] args) {

        // Game state variables
        char player1Symbol;
        char player2Symbol;
        int currentPlayer;

        // Random toss
        Random rand = new Random();
        int toss = rand.nextInt(2); // 0 or 1

        System.out.println("UC2: Toss to Decide First Player and Symbol\n");

        // Conditional logic
        if (toss == 0) {
            System.out.println("Player 1 wins the toss!");

            player1Symbol = 'X';
            player2Symbol = 'O';
            currentPlayer = 1;

        } else {
            System.out.println("Player 2 wins the toss!");

            player1Symbol = 'O';
            player2Symbol = 'X';
            currentPlayer = 2;
        }

        // Display assignments
        System.out.println("\nPlayer 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);
        System.out.println("Player " + currentPlayer + " will start first.");
    }
}
