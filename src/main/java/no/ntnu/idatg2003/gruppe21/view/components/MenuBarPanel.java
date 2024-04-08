package no.ntnu.idatg2003.gruppe21.view.components;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import no.ntnu.idatg2003.gruppe21.model.game_logic.ChaosGame;
import no.ntnu.idatg2003.gruppe21.model.game_logic.ChaosGameDescription;
import no.ntnu.idatg2003.gruppe21.model.game_logic.ChaosGameDescriptionFactory;
import no.ntnu.idatg2003.gruppe21.model.game_logic.ChaosGameFileHandler;
import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;

public class MenuBarPanel extends VBox {
    private ChoiceBox<String> fractalChoiceBox;
    private FractalCanvas fractalCanvas;
    private ChaosGame chaosGame;
    private ChaosGameFileHandler fileHandler;
    private int width;
    private int height;
    private FractalDisplay fractalDisplay;





    public MenuBarPanel() { // Oppdater konstruktøren for å ta imot FractalCanvas
        ChaosGameFileHandler fileHandler = new ChaosGameFileHandler();
        this.fractalCanvas = new FractalCanvas();

        // Oppretter knapper med ikoner for forskjellige operasjoner
        Button newFractalBtn = createButtonWithIcon("/styling/Icons/new_game.png", "Ny Fraktal", "newFractalBtn", 0.25);
        Button saveFractalBtn = createButtonWithIcon("/styling/Icons/save.png", "Lagre Fraktal", "saveFractalBtn", 0.15);
        Button loadFractalBtn = createButtonWithIcon("/styling/Icons/load.png", "Last inn Fraktal", "loadFractalBtn", 0.15);

        // Legger til ActionEvent-håndterere for knappene
        newFractalBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                // Vis choiceBox når "New Fractal" knappen er trykket
                fractalChoiceBox.setVisible(true);
            }
        });
        saveFractalBtn.setOnAction(event -> saveFractal());
        loadFractalBtn.setOnAction(event -> loadFractal());

        // Legger til knappene til denne VBox
        this.getChildren().addAll(newFractalBtn, saveFractalBtn, loadFractalBtn);

        // Opprett en ChoiceBox med fraktalalternativene
        fractalChoiceBox = new ChoiceBox<>();
        fractalChoiceBox.getItems().addAll("Sierpinski Triangle", "Barnsley Fern", "Julia Set");
        fractalChoiceBox.setValue("Sierpinski Triangle");  // Sett standardverdien
        fractalChoiceBox.setVisible(false); // Gjør choiceBox usynlig til å begynne med

        // Legger til ChoiceBox til denne VBox
        this.getChildren().add(fractalChoiceBox);

        fractalChoiceBox.setOnAction(event -> {
            // Hent valget fra ChoiceBox
            String choice = fractalChoiceBox.getValue();

            // Generer fraktalen basert på valget
            ChaosGameDescription description;
            switch (choice) {
                case "Sierpinski Triangle":
                    // Generer Sierpinski Triangle fraktal
                    description = ChaosGameDescriptionFactory.createSierpinskiTriangle();
                    break;
                case "Barnsley Fern":
                    // Generer Barnsley Fern fraktal
                    description = ChaosGameDescriptionFactory.createBarnsleyFern();
                    break;
                case "Julia Set":
                    // Generer Julia Set fraktal
                    // Her bruker vi en standardverdi for 'c'. Du kan endre dette til å hente en verdi fra brukeren.
                    description = ChaosGameDescriptionFactory.createJuliaSet(new Vector2D(0, 0));
                    break;
                default:
                    throw new IllegalArgumentException("Unknown fractal type: " + choice);
            }

            // Create a new ChaosGame instance with the generated description
            ChaosGame chaosGame = new ChaosGame(description, (int) fractalCanvas.getWidth(), (int) fractalCanvas.getHeight());

            // Update the FractalCanvas with the new ChaosGame instance
            fractalCanvas.updateChaosGame(chaosGame);
        });
    }




    private Button createButtonWithIcon(String iconFileName, String tooltipText, String buttonId, double sizeFactor) {
        try {
            URL resourceUrl = getClass().getResource(iconFileName);
            if (resourceUrl == null) {
                throw new FileNotFoundException("Resource not found: " + iconFileName);
            }
            java.nio.file.Path path = java.nio.file.Paths.get(resourceUrl.toURI());
            Image image = new Image(java.nio.file.Files.newInputStream(path));
            ImageView icon = new ImageView(image);
            icon.setFitWidth(image.getWidth() * sizeFactor); // Set new width
            icon.setFitHeight(image.getHeight() * sizeFactor); // Set new height
            Button button = new Button();
            button.setId(buttonId); // Set the unique ID for the button
            button.setGraphic(icon);
            button.setTooltip(new Tooltip(tooltipText));
            return button;
        } catch (URISyntaxException | IOException e) {
            throw new RuntimeException("Failed to load icon: " + iconFileName, e);
        }
    }

    private void createNewFractal() {
        String selectedFractal = fractalChoiceBox.getValue();
        ChaosGameDescription description = createChaosGameDescription(selectedFractal);
        chaosGame = new ChaosGame(description, width, height);
        updateFractalCanvas();
    }

    private ChaosGameDescription createChaosGameDescription(String selectedFractal) {
        switch (selectedFractal) {
            case "Sierpinski Triangle":
                return ChaosGameDescriptionFactory.createSierpinskiTriangle();
            case "Barnsley Fern":
                return ChaosGameDescriptionFactory.createBarnsleyFern();
            case "Julia Set":
                // Her bruker vi en standardverdi for 'c'. Du kan endre dette til å hente en verdi fra brukeren.
                return ChaosGameDescriptionFactory.createJuliaSet(new Vector2D(0, 0));
            default:
                throw new IllegalStateException("Unexpected value: " + selectedFractal);
        }
    }




    private void saveFractal() {
        // Call the writeToFile method of fileHandler
        try {
            // Get the current ChaosGameDescription from your ChaosGame instance
            ChaosGameDescription currentDescription = chaosGame.getDescription();
            // Replace "path/to/save/file" with the actual path where you want to save the file
            fileHandler.writeToFile(currentDescription, "path/to/save/file");
        } catch (IOException e) {
            // Handle the exception
            e.printStackTrace();
        }
    }

    private void loadFractal() {
        // Call the readFromFile method of fileHandler
        try {
            // Replace "path/to/load/file" with the actual path where you have the file
            ChaosGameDescription description = fileHandler.readFromFile("path/to/load/file");
            // Now you can use the loaded description to create a new ChaosGame instance
            // Replace width and height with the actual width and height you want for the new ChaosGame instance
            chaosGame = new ChaosGame(description, width, height);
        } catch (IOException e) {
            // Handle the exception
            e.printStackTrace();
        }
    }
    private void updateFractalCanvas() {
        fractalCanvas.updateChaosGame(chaosGame);
        fractalCanvas.setDrawOnCanvas(true); // Sett denne til true eller false avhengig av dine behov.

        // Hent WritableImage fra FractalCanvas
        WritableImage fractalImage = (WritableImage) fractalCanvas.getImageView().getImage();

        // Oppdater FractalDisplay med det hentede bildet
        fractalDisplay.displayFractal(fractalImage);
    }

}
        // Kall metoden i ChaosGameFileHandler for å laste inn et fraktalbilde fra en fil
        // Du må kanskje legge til en dialogboks for å la brukeren velge hvilken fil de vil laste inn


