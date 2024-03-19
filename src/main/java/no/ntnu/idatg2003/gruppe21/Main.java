package no.ntnu.idatg2003.gruppe21;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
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
            System.out.print("Enter your choice: ");
            input = reader.readLine();

            switch (input) {
                case "1":
                    System.out.print("Enter file path: ");
                    String filePath = reader.readLine();
                    try {
                        game = new ChaosGame(fileHandler.readFromFile(filePath), 80, 80);
                        System.out.println("Description read from file successfully.");
                    } catch (IOException e) {
                        System.out.println("Error reading from file: " + e.getMessage());
                    }
                    break;
                case "2":
                    if (game != null) {
                        System.out.print("Enter file path: ");
                        filePath = reader.readLine();
                        try {
                            fileHandler.writeToFile(game.getDescription(), filePath);
                            System.out.println("Description written to file successfully.");
                        } catch (IOException e) {
                            System.out.println("Error writing to file: " + e.getMessage());
                        }
                    } else {
                        System.out.println("No game description available.");
                    }
                    break;
                case "3":
                    if (game != null) {
                        System.out.print("Enter number of iterations: ");
                        int iterations = Integer.parseInt(reader.readLine());
                        game.runSteps(iterations);
                        System.out.println("Iterations run successfully.");
                    } else {
                        System.out.println("No game description available.");
                    }
                    break;
                case "4":
                    if (game != null) {
                        // Print ASCII fractal to console
                        // This is a placeholder, replace with your own implementation
                        System.out.println("Printing ASCII fractal...");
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