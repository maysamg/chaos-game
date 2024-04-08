package no.ntnu.idatg2003.gruppe21;


import no.ntnu.idatg2003.gruppe21.model.game_logic.ChaosGameDescription;
import no.ntnu.idatg2003.gruppe21.model.game_logic.ChaosGameFileHandler;
import no.ntnu.idatg2003.gruppe21.model.math_classes.Complex;
import no.ntnu.idatg2003.gruppe21.model.transform.AffineTransform2D;
import no.ntnu.idatg2003.gruppe21.model.transform.JuliaTransform;
import no.ntnu.idatg2003.gruppe21.model.transform.Transform2D;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ChaosGameFileHandlerTest {
    private ChaosGameFileHandler fileHandler;

    @BeforeEach
    public void setUp() {
        fileHandler = new ChaosGameFileHandler();
    }

    @Test
    public void readFromFileReturnsCorrectAffine2DTransformation() throws IOException {
        ChaosGameDescription description = fileHandler.readFromFile("Affine2D.csv");

        List<Transform2D> transforms = description.getTransforms();
        assertEquals(1, transforms.size());
        assertTrue(transforms.get(0) instanceof AffineTransform2D);

        AffineTransform2D transform = (AffineTransform2D) transforms.get(0);
        assertEquals(1.0, transform.getA());
        assertEquals(2.0, transform.getB());
        // Continue for other parameters...
    }

    @Test
    public void readFromFileReturnsCorrectJuliaTransformation() throws IOException {
        ChaosGameDescription description = fileHandler.readFromFile("Julia.csv");

        List<Transform2D> transforms = description.getTransforms();
        assertEquals(1, transforms.size());
        assertTrue(transforms.get(0) instanceof JuliaTransform);

        JuliaTransform transform = (JuliaTransform) transforms.get(0);
        assertEquals(new Complex(1.0, 2.0), transform.getPoint());
    }

    @Test
    public void readFromFileThrowsExceptionForNonexistentFile() {
        assertThrows(IOException.class, () -> fileHandler.readFromFile("nonexistent.txt"));
    }

    @Test
    public void readFromFileIgnoresComments() throws IOException {
        ChaosGameDescription description = fileHandler.readFromFile("comments.txt");

        List<Transform2D> transforms = description.getTransforms();
        assertEquals(1, transforms.size());
        assertTrue(transforms.get(0) instanceof AffineTransform2D);

        AffineTransform2D transform = (AffineTransform2D) transforms.get(0);
        assertEquals(1.0, transform.getA());
        assertEquals(2.0, transform.getB());
        // Continue for other parameters...
    }
}