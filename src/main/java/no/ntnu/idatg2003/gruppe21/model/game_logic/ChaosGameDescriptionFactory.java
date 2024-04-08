package no.ntnu.idatg2003.gruppe21.model.game_logic;

import no.ntnu.idatg2003.gruppe21.model.game_logic.ChaosGameDescription;
import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.model.transform.AffineTransform2D;
import no.ntnu.idatg2003.gruppe21.model.transform.Transform2D;

import java.util.Arrays;
import java.util.List;

public class ChaosGameDescriptionFactory {

    public static ChaosGameDescription createSierpinskiTriangle() {
        List<Transform2D> transforms = Arrays.asList(
                new AffineTransform2D(0.5, 0, 0, 0.5, 0, 0),
                new AffineTransform2D(0.5, 0, 0, 0.5, 0.5, 0),
                new AffineTransform2D(0.5, 0, 0, 0.5, 0.25, 0.5)
        );
        Vector2D minCoords = new Vector2D(0, 0);
        Vector2D maxCoords = new Vector2D(1, 1);
        return new ChaosGameDescription(transforms, minCoords, maxCoords);
    }

    public static ChaosGameDescription createBarnsleyFern() {
        // Eksempeltransformasjoner for Barnsley-bregnen
        List<Transform2D> transforms = Arrays.asList(
                // Transformasjoner defineres her basert på de faktiske verdiene for Barnsley-bregnen
        );
        Vector2D minCoords = new Vector2D(-2.1820, 0);
        Vector2D maxCoords = new Vector2D(2.6558, 9.9983);
        return new ChaosGameDescription(transforms, minCoords, maxCoords);
    }

    public static ChaosGameDescription createJuliaSet(Vector2D c) {
        // Eksempel på hvordan en Julia-mengde kan defineres
        // Merk: Den faktiske implementasjonen av Julia-settet vil avhenge av spesifikke transformasjoner som anvender 'c'
        List<Transform2D> transforms = Arrays.asList(
                // Transformasjoner for en Julia-mengde basert på komplekst tall 'c'
        );
        Vector2D minCoords = new Vector2D(-1.5, -1.5);
        Vector2D maxCoords = new Vector2D(1.5, 1.5);
        return new ChaosGameDescription(transforms, minCoords, maxCoords);
    }
}
