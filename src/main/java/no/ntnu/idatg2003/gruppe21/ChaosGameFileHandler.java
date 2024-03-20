package no.ntnu.idatg2003.gruppe21;

import no.ntnu.idatg2003.gruppe21.math_classes.Complex;
import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.transform.AffineTransform2D;
import no.ntnu.idatg2003.gruppe21.transform.JuliaTransform;
import no.ntnu.idatg2003.gruppe21.transform.Transform2D;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * <h2>ChaosGameFileHandler class</h2>
 * <p>This class is used to read and write chaos game descriptions to and from files.</p>
 * <p><b>Usage:</b></p>
 * <pre>
 *     ChaosGameFileHandler handler = new ChaosGameFileHandler();
 *     ChaosGameDescription description = handler.readFromFile("path/to/file");
 *     handler.writeToFile(description, "path/to/file");
 * </pre>
 *
 * <pre>
 *        <
 */
public class ChaosGameFileHandler {

    private static final String REPOSITORY_PATH = "src/main/resources/TxtForGame/";
    private static final String DEFAULT_AFFINE_PATH = "src/main/resources/TxtForGame/Affine2D.csv";
    private static final String DEFAULT_JULIA_PATH = "src/main/resources/TxtForGame/Julia.csv";
    /**
     * <h3><u>ClassTitle</u></h3>
     * <p>This class represents </p>
     * <i> some explanations </i>
     *
     *
     *<p><b>Usage:</b>
     * <p>
     *
     * </p>
     * @param relativePath
     * @return
     * @throws IOException
     */
    public ChaosGameDescription readFromFile(String relativePath) throws IOException {
        Path filePath = Paths.get(REPOSITORY_PATH, relativePath);
        List<Transform2D> transforms = new ArrayList<>();
        Vector2D minCoords = null;
        Vector2D maxCoords = null;
        String transformType = null;

        try (Scanner scanner = new Scanner(filePath.toFile())) {
            scanner.useLocale(Locale.ENGLISH);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue; // Ignorer tomme linjer og kommentarer.
                }
                //TODO: endre continue siden dette ikke er god praksis i henhold til sikkerhet


                if (transformType == null) {
                    transformType = line;
                    continue;
                }

                String[] tokens = line.split(",\\s*");
                if (minCoords == null && maxCoords == null) {
                    minCoords = new Vector2D(Double.parseDouble(tokens[0]), Double.parseDouble(tokens[1]));
                    maxCoords = new Vector2D(Double.parseDouble(tokens[2]), Double.parseDouble(tokens[3]));
                } else {
                    transforms.add(parseTransform(tokens, transformType));
                }
            }
        }

        return new ChaosGameDescription(transforms, minCoords, maxCoords);
    }
    /**
     *   <h3><u>method title</u></h3>
     * <p>This class represents </p>
     * <i> some explanations </i>
     *
     *
     *<p><b>Usage:</b>
     * <p>
     *
     * </p>
     */
    private Transform2D parseTransform(String[] tokens, String transformType) {
        if (transformType.equalsIgnoreCase("Affine2D")) {
            return new AffineTransform2D(
                    Double.parseDouble(tokens[0]), Double.parseDouble(tokens[1]),
                    Double.parseDouble(tokens[2]), Double.parseDouble(tokens[3]),
                    Double.parseDouble(tokens[4]), Double.parseDouble(tokens[5]));
        } else if (transformType.equalsIgnoreCase("Julia")) {
            return new JuliaTransform(
                    new Complex(Double.parseDouble(tokens[0]), Double.parseDouble(tokens[1])),
                    Integer.parseInt(tokens[2]));
        }
        throw new IllegalArgumentException("Ukjent transformasjonstype: " + transformType);
    }

    /**
     * <h3><u>ClassTitle</u></h3>
     * <p>This class represents </p>
     * <i> some explanations </i>
     *
     *
     *<p><b>Usage:</b>
     * <p>
     *
     * </p>
     * @param description
     * @param relativePath
     * @throws IOException
     */
    public void writeToFile(ChaosGameDescription description, String relativePath) throws IOException {
        Path filePath = Paths.get(REPOSITORY_PATH, relativePath);
        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            String transformType = description.getTransforms().get(0) instanceof AffineTransform2D ? "Affine2D" : "Julia";
            writer.write(transformType + "\n");
            writer.write(description.getMinCoords().getX0() + ", " + description.getMinCoords().getX1() + "\n");
            writer.write(description.getMaxCoords().getX0() + ", " + description.getMaxCoords().getX1() + "\n");
            for (Transform2D transform : description.getTransforms()) {
                if (transform instanceof AffineTransform2D) {
                    AffineTransform2D affine = (AffineTransform2D) transform;
                    writer.write(affine.getA() + ", " + affine.getB() + ", " +
                            affine.getC() + ", " + affine.getD() + ", " +
                            affine.getE() + ", " + affine.getF() + "\n");
                } else if (transform instanceof JuliaTransform) {
                    JuliaTransform julia = (JuliaTransform) transform;
                    writer.write(julia.getPoint().getRealPart() + ", " + julia.getPoint().getImaginaryPart() + "\n");
                }
            }
        }
    }

    public String getDefaultFilePath() {
        return type.equalsIgnoreCase("Affine2D") ? DEFAULT_AFFINE_PATH : DEFAULT_JULIA_PATH;
    }

}

