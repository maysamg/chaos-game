package no.ntnu.idatg2003.gruppe21.view.components;

import javafx.geometry.Side;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.VBox;
import no.ntnu.idatg2003.gruppe21.model.game_logic.*;
import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;

public class MenuBarPanel extends VBox {
    private FractalCanvas fractalCanvas;
    private FractalDisplay fractalDisplay;
    private ChaosGameFileHandler fileHandler;

    private ChoiceBox<String> fractalChoiceBox;
    private ChaosGame chaosGame;

    public MenuBarPanel(FractalCanvas fractalCanvas, FractalDisplay fractalDisplay) {
        this.fractalCanvas = fractalCanvas;
        this.fractalDisplay = fractalDisplay;
        this.fileHandler = new ChaosGameFileHandler();

        // Opprett knappene direkte
        ImageView newFractalIcon = new ImageView(new Image(getClass().getResourceAsStream("/styling/Icons/new_game.png")));
        newFractalIcon.setFitWidth(20);
        newFractalIcon.setPreserveRatio(true);
        Button newFractalBtn = new Button();
        newFractalBtn.setId("newFractalBtn");
        newFractalBtn.setGraphic(newFractalIcon);
        newFractalBtn.setTooltip(new Tooltip("Create a new fractal"));

        ImageView saveFractalIcon = new ImageView(new Image(getClass().getResourceAsStream("/styling/Icons/save.png")));
        saveFractalIcon.setFitWidth(20);
        saveFractalIcon.setPreserveRatio(true);
        Button saveFractalBtn = new Button();
        saveFractalBtn.setId("saveFractalBtn");
        saveFractalBtn.setGraphic(saveFractalIcon);
        saveFractalBtn.setTooltip(new Tooltip("Save the current fractal"));

        ImageView loadFractalIcon = new ImageView(new Image(getClass().getResourceAsStream("/styling/Icons/load.png")));
        loadFractalIcon.setFitWidth(20);
        loadFractalIcon.setPreserveRatio(true);
        Button loadFractalBtn = new Button();
        loadFractalBtn.setId("loadFractalBtn");
        loadFractalBtn.setGraphic(loadFractalIcon);
        loadFractalBtn.setTooltip(new Tooltip("Load a fractal from a file"));

        //newFractalBtn.setOnAction(event -> createNewFractal());
        saveFractalBtn.setOnAction(event -> saveFractal());
        loadFractalBtn.setOnAction(event -> loadFractal());

        this.setSpacing(5); // Setter avstanden mellom knappene til 5
        this.getChildren().addAll(newFractalBtn, saveFractalBtn, loadFractalBtn);
        this.setMinWidth(40);
        this.setMaxWidth(40);
        this.setPrefWidth(40);

        // Create a ContextMenu for the newFractalBtn
        ContextMenu fractalMenu = new ContextMenu();
        MenuItem sierpinskiTriangleItem = new MenuItem("Sierpinski Triangle");
        MenuItem barnsleyFernItem = new MenuItem("Barnsley Fern");
        MenuItem juliaSetItem = new MenuItem("Julia Set");
        fractalMenu.getItems().addAll(sierpinskiTriangleItem, barnsleyFernItem, juliaSetItem);

        newFractalBtn.setOnAction(event -> fractalMenu.show(newFractalBtn, Side.BOTTOM, 0, 0));

        sierpinskiTriangleItem.setOnAction(event -> createNewFractal("Sierpinski Triangle"));
        barnsleyFernItem.setOnAction(event -> createNewFractal("Barnsley Fern"));
        juliaSetItem.setOnAction(event -> createNewFractal("Julia Set"));

        fractalChoiceBox = new ChoiceBox<>();
        fractalChoiceBox.getItems().addAll("Sierpinski Triangle", "Barnsley Fern", "Julia Set");
        fractalChoiceBox.setValue("Sierpinski Triangle");
        fractalChoiceBox.setVisible(false);

        this.getChildren().add(fractalChoiceBox);

        fractalChoiceBox.setOnAction(event -> {
            String choice = fractalChoiceBox.getValue();
            createNewFractal(choice);
        });

    }
/*
    private ChaosGameDescription createChaosGameDescription(String selectedFractal) {
        switch (selectedFractal) {
            case "Sierpinski Triangle":
                return ChaosGameDescriptionFactory.createSierpinskiTriangle();
            case "Barnsley Fern":
                return ChaosGameDescriptionFactory.createBarnsleyFern();
            case "Julia Set":
                return ChaosGameDescriptionFactory.createJuliaSet(new Vector2D(0, 0));
            default:
                throw new IllegalStateException("Unexpected value: " + selectedFractal);
        }
    }

 */

    private void createNewFractal(String fractalType) {
        ChaosGameDescription description;
        switch (fractalType) {
            case "Sierpinski Triangle":
                description = ChaosGameDescriptionFactory.createSierpinskiTriangle();
                break;
            case "Barnsley Fern":
                description = ChaosGameDescriptionFactory.createBarnsleyFern();
                break;
            case "Julia Set":
                description = ChaosGameDescriptionFactory.createJuliaSet(new Vector2D(0, 0)); // Du kan endre Vector2D-verdien basert på dine behov
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + fractalType);
        }
        chaosGame = new ChaosGame(description, (int) fractalCanvas.getWidth(), (int) fractalCanvas.getHeight());
        chaosGame.runSteps(10000); // Kjør 10000 steg i kaosspillet
        fractalCanvas.updateChaosGame(chaosGame); // Oppdater FractalCanvas med det nye ChaosGame-objektet
        updateFractalCanvas();
    }

    private void saveFractal() {
        try {
            ChaosGameDescription currentDescription = chaosGame.getDescription();
            fileHandler.writeToFile(currentDescription, "path/to/save/file");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadFractal() {
        try {
            ChaosGameDescription description = fileHandler.readFromFile("path/to/load/file");
            chaosGame = new ChaosGame(description, (int) fractalCanvas.getWidth(), (int) fractalCanvas.getHeight());
            updateFractalCanvas();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void updateFractalCanvas() {
        fractalCanvas.updateChaosGame(chaosGame);
        fractalCanvas.setDrawOnCanvas(true);
        WritableImage fractalImage = (WritableImage) fractalCanvas.getImageView().getImage();
        fractalDisplay.displayFractal(fractalImage);
    }
}