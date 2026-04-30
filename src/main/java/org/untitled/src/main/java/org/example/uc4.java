package org.example;

public class uc4 {

    // Utility method to convert slot → row & column
    public static int[] getRowCol(int slot) {

        // Convert to 0-based index
        int index = slot - 1;

        // Calculate row and column
        int row = index / 3;
        int col = index % 3;

        return new int[]{row, col};
    }

    public static void main(String[] args) {

        System.out.println("UC4: Convert Slot Number to Row & Column\n");

        int slot = 5; // Example input (you can replace with UC3 input)

        int[] position = getRowCol(slot);

        System.out.println("Slot: " + slot);
        System.out.println("Row: " + position[0]);
        System.out.println("Column: " + position[1]);
    }
}
