package no.ntnu.idatg2003.gruppe21.view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import no.ntnu.idatg2003.gruppe21.view.components.FractalCanvas;
import no.ntnu.idatg2003.gruppe21.view.components.FractalDisplay;
import no.ntnu.idatg2003.gruppe21.view.components.MenuBarPanel;
import no.ntnu.idatg2003.gruppe21.view.components.ToolPanel;

public class ChaosGameGUI extends Application {
    private FractalCanvas fractalCanvas;
    private ToolPanel toolPanel;
    private FractalDisplay fractalDisplay;
    private MenuBarPanel menuBarPanel;

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();

        fractalCanvas = new FractalCanvas();
        fractalCanvas.setDrawOnCanvas(true);
        fractalDisplay = new FractalDisplay(fractalCanvas);
        fractalDisplay.displayFractal((WritableImage) fractalCanvas.getImageView().getImage());

        root.setCenter(fractalDisplay); // Legg til FractalDisplay i midten av BorderPane

        // Verktøypanel
        toolPanel = new ToolPanel();
        root.setRight(toolPanel); // Setter ToolPanel på høyre side av BorderPane

        // Menylinje
        menuBarPanel = new MenuBarPanel(fractalCanvas, fractalDisplay); // Send FractalCanvas og FractalDisplay til MenuBarPanel
        root.setLeft(menuBarPanel); // Setter MenuBarPanel på toppen av BorderPane

        Scene scene = new Scene(root, 1000, 800);
        scene.getStylesheets().add(getClass().getResource("/styling/Gui-Style.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}



//TODO: legge til funksjonalitet for steps, pause og resume for å kunne være med på utviklingen av bilde
