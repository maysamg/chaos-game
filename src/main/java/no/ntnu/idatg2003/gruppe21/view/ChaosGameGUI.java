package no.ntnu.idatg2003.gruppe21.view;

import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.BorderPane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import no.ntnu.idatg2003.gruppe21.view.components.FractalCanvas;
import no.ntnu.idatg2003.gruppe21.view.components.FractalDisplay;
import no.ntnu.idatg2003.gruppe21.view.components.MenuBarPanel;
import no.ntnu.idatg2003.gruppe21.view.components.ToolPanel;

import java.util.logging.Logger;

public class ChaosGameGUI extends Application {
    private FractalCanvas fractalCanvas;
    private ToolPanel toolPanel;
    private FractalDisplay fractalDisplay;
    private MenuBarPanel menuBarPanel;

    // Opprett en Logger-instans
    private static final Logger logger = Logger.getLogger(ChaosGameGUI.class.getName());

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();

        fractalCanvas = new FractalCanvas();
        fractalCanvas.setDrawOnCanvas(true);
        fractalDisplay = new FractalDisplay(fractalCanvas);
        fractalDisplay.displayFractal((WritableImage) fractalCanvas.getImageView().getImage());

        root.setCenter(fractalDisplay); // Legg til FractalDisplay i midten av BorderPane
        logger.info("FractalDisplay added to the center of BorderPane");

        // Verktøypanel
        toolPanel = new ToolPanel();
        root.setRight(toolPanel); // Setter ToolPanel på høyre side av BorderPane

        // Menylinje
        menuBarPanel = new MenuBarPanel(fractalCanvas, fractalDisplay); // Send FractalCanvas og FractalDisplay til MenuBarPanel
        root.setLeft(menuBarPanel); // Setter MenuBarPanel på toppen av BorderPane



        // Hent skjermstørrelsen
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        // Sett scenestørrelsen til en prosentandel av skjermstørrelsen
        double windowWidth = screenBounds.getWidth() * 0.8; // 80% av skjermens bredde
        double windowHeight = screenBounds.getHeight() * 0.8; // 80% av skjermens høyde

        primaryStage.setWidth(windowWidth);
        primaryStage.setHeight(windowHeight);

        // Plasser vinduet i midten av skjermen
        primaryStage.setX(screenBounds.getMinX() + screenBounds.getWidth() * 0.1);
        primaryStage.setY(screenBounds.getMinY() + screenBounds.getHeight() * 0.1);


        Scene scene = new Scene(root, 1000, 800);
        scene.getStylesheets().add(getClass().getResource("/styling/Gui-Style.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}