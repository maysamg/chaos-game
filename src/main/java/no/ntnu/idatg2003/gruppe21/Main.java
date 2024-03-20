package no.ntnu.idatg2003.gruppe21;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.logging.Logger;
import java.util.logging.Level;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) throws IOException {
        ChaosGameFileHandler fileHandler = new ChaosGameFileHandler();
        ChaosGame game = null;

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String input;

        while (true) {
            logger.info("1. Read description from file");
            logger.info("2. Write description to file");
            logger.info("3. Run a given number of iterations");
            logger.info("4. Print ASCII fractal to console");
            logger.info("5. Exit");
            logger.info("Enter your choice: ");
            input = reader.readLine();

            switch (input) {
                case "1":
                    try {
                        game = new ChaosGameFileHandler(fileHandler.readFromFile(fileHandler.getDefaultFilePath()), 80, 80);
                        logger.info("Description read from file successfully.");
                    } catch (IOException e) {
                        logger.log(Level.SEVERE, "Error reading from file: ", e);
                    }
                    break;
                case "2":
                    if (game != null) {
                        try {
                            fileHandler.writeToFile(game.getDescription(), fileHandler.getDefaultFilePath());
                            logger.info("Description written to file successfully.");
                        } catch (IOException e) {
                            logger.log(Level.SEVERE, "Error writing to file: ", e);
                        }
                    } else {
                        logger.warning("No game description available.");
                    }
                    break;
                case "3":
                    if (game != null) {
                        logger.info("Enter number of iterations: ");
                        int iterations = Integer.parseInt(reader.readLine());
                        game.runSteps(iterations);
                        logger.info("Iterations run successfully.");
                    } else {
                        logger.warning("No game description available.");
                    }
                    break;
                case "4":
                    if (game != null) {
                        logger.info("Printing ASCII fractal...");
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
                        logger.warning("No game description available.");
                    }
                    break;
                case "5":
                    logger.info("Exiting...");
                    return;
                default:
                    logger.warning("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
    }
}
