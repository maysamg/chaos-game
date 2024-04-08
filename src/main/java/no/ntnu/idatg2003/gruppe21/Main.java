package no.ntnu.idatg2003.gruppe21;

import no.ntnu.idatg2003.gruppe21.model.game_logic.ChaosGame;
import no.ntnu.idatg2003.gruppe21.model.game_logic.ChaosGameFileHandler;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    private static final String AFFINE_PATH = "/TxtForGame/Affine2D.csv";
    private static final String JULIA_PATH = "/TxtForGame/Julia.csv";
    public static void main(String[] args) throws IOException {
        ChaosGameFileHandler fileHandler = new ChaosGameFileHandler();
        ChaosGame game = null;

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String input;

        while (true) {
            System.out.println("1. Read description from file");
            System.out.println("2. Write description to file");
            System.out.println("3. Run a given number of iterations");
            System.out.println("4. Print ASCII fractal to console");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");
            input = reader.readLine();

            switch (input) {
                case "1":
                    try {
                        game = new ChaosGame(fileHandler.readFromFile(AFFINE_PATH), 80, 80);
                        System.out.println("Affine success.");
                        fileHandler.readFromFile(JULIA_PATH);
                        System.out.println("Julia success.");
                        fileHandler.readFromFile("/NewFiles/testfil.csv");
                        System.out.println("testfil success.");
                    } catch (IOException e) {
                        System.err.println("Error reading from file: " + e);
                    }
                    break;
                case "2":
                    if (game != null) {
                        try {
                            fileHandler.writeToFile(game.getDescription(), "testfil.csv");
                            System.out.println("Description written to file successfully.");
                        } catch (IOException e) {
                            System.err.println("Error writing to file: " + e);
                        }
                    } else {
                        System.out.println("No game description available.");
                    }
                    break;
                case "3":
                    if (game != null) {
                        System.out.println("Enter number of iterations: ");
                        int iterations = Integer.parseInt(reader.readLine());
                        game.runSteps(iterations);
                        System.out.println("Iterations run successfully.");
                    } else {
                        System.out.println("No game description available.");
                    }
                    break;
                case "4":
                    if (game != null) {
                        System.out.println("Printing ASCII fractal...");
                        boolean[][] grid = game.getGrid();
                        for (int i = 0; i < grid.length; i++) {
                            for (int j = 0; j < grid[i].length; j++) {
                                if (grid[i][j]) {
                                    System.out.print("#");
                                } else {
                                    System.out.print(" ");
                                }
                            }
                            System.out.println();
                        }
                    } else {
                        System.out.println("No game description available.");
                    }
                    break;
                case "5":
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
    }
}
