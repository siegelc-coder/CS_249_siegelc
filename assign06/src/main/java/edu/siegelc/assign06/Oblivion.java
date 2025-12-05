package edu.siegelc.assign06;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Oblivion {

    public static void main(String[] args) {
        GameState gameState = new GameState();

        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter level filename:");
        String filename = keyboard.nextLine();

        String errorMessage = null;

        try (Scanner file = new Scanner(new File(filename))) {
            gameState.load(file);
        } catch (FileNotFoundException e) {
            errorMessage = "Game File Error: " + filename + " not found!";
        } catch (GameFileException e) {
            errorMessage = "Game File Error: " + e.getMessage();
        }

        // Get game board string and normalize it
        String boardOutput = normalizeBoardOutput(gameState.toString());

        // Print the game board
        System.out.println(boardOutput);

        // Only print ERR header and message if there is an actual error
        if (errorMessage != null) {
            System.out.println();          // single blank line before ERR
            System.out.println("ERR:");
            System.out.print(errorMessage); // no final newline
        }
    }

    /**
     * Ensures the board output:
     * - Trims only trailing blank lines
     * - Keeps interior empty lines intact
     */
    private static String normalizeBoardOutput(String str) {
        String[] lines = str.split("\\r?\\n", -1); // keep trailing empty strings
        int end = lines.length;

        // Remove trailing blank lines
        while (end > 0 && lines[end - 1].trim().isEmpty()) {
            end--;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < end; i++) {
            sb.append(lines[i]);
            if (i < end - 1) sb.append("\n");
        }

        return sb.toString();
    }
}

