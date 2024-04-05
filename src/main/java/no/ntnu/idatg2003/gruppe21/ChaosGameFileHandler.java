package no.ntnu.idatg2003.gruppe21;

import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.math_classes.Complex;
import no.ntnu.idatg2003.gruppe21.transform.AffineTransform2D;
import no.ntnu.idatg2003.gruppe21.transform.JuliaTransform;
import no.ntnu.idatg2003.gruppe21.transform.Transform2D;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChaosGameFileHandler {

    // Stier til CSV-filene relatert til ressursmappen



    public ChaosGameDescription readFromFile(String fileName) throws IOException {
        InputStream inputStream = getClass().getResourceAsStream( fileName);
        if (inputStream == null) {
            throw new FileNotFoundException("Resource not found: " + fileName);
        }


        String transformType = null;

        try (Scanner scanner = new Scanner(inputStream, StandardCharsets.UTF_8.name())) {
            if (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.contains("#")) {
                    String[] parts = line.split("#", 2);
                    transformType = parts[0].trim(); // Use the first part as the values
                } else {
                    transformType = scanner.nextLine().trim(); // Read transformation type
                }
            }
            if (transformType.equalsIgnoreCase("Affine2D")) {
                return readAffine2D(scanner);
            } else if (transformType.equalsIgnoreCase("Julia")) {
                return readJulia(scanner);
            }
        } catch (IllegalArgumentException e) {
            throw new IOException("Error reading from file: " + e);
        }
        return null;
    }

    private ChaosGameDescription readAffine2D(Scanner scanner) {
        List<Transform2D> transforms = new ArrayList<>();
        Vector2D minCoords = null;
        Vector2D maxCoords = null;
        int linenumber = 1;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                throw new IllegalArgumentException("Empty line in the file");
            }
            else if (line.contains("#")) {
                String[] lines = line.split("#");
                line = lines[0];
                String comment = lines[1];
                //todo: use the comment
            }
            linenumber++;
            String[] tokens = line.split(",\\s*");
            if (minCoords == null && linenumber == 2) {
                minCoords = new Vector2D(Double.parseDouble(tokens[0]), Double.parseDouble(tokens[1]));
            } else if (maxCoords == null && linenumber == 3) {
                maxCoords = new Vector2D(Double.parseDouble(tokens[0]), Double.parseDouble(tokens[1]));
            } else {
                transforms.add(new AffineTransform2D(
                        Double.parseDouble(tokens[0]), Double.parseDouble(tokens[1]),
                        Double.parseDouble(tokens[2]), Double.parseDouble(tokens[3]),
                        Double.parseDouble(tokens[4]), Double.parseDouble(tokens[5])));
            }
        }

        return new ChaosGameDescription(transforms, minCoords, maxCoords);
    }

    private ChaosGameDescription readJulia(Scanner scanner) {
        List<Transform2D> transforms = new ArrayList<>();
        Vector2D minCoords = null;
        Vector2D maxCoords = null;
        int linenumber = 1;
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                throw new IllegalArgumentException("Empty line in the file");
            }
            else if (line.contains("#")) {
                String[] lines = line.split("#");
                line = lines[0];
                String comment = lines[1];
                //todo: use the comment
            }
            linenumber++;
            System.out.println(line);
            System.out.println(linenumber);

            String[] tokens = line.split(",\\s*");
            if (minCoords == null && linenumber == 2) {
                minCoords = new Vector2D(Double.parseDouble(tokens[0]), Double.parseDouble(tokens[1]));
                System.out.println(minCoords.getX0() + " " + minCoords.getX1());
            } else if (maxCoords == null && linenumber == 3) {
                maxCoords = new Vector2D(Double.parseDouble(tokens[0]), Double.parseDouble(tokens[1]));
                System.out.println(maxCoords.getX0() + " " + maxCoords.getX1());
            } else {
                transforms.add(new JuliaTransform(new Complex(Double.parseDouble(tokens[0]), Double.parseDouble(tokens[1])), 0));
            }
            System.out.println(transforms.size());
        }

        return new ChaosGameDescription(transforms, minCoords, maxCoords);
    }


    public void writeToFile(ChaosGameDescription description, String resourcePath) throws IOException {
        String classDirectory = getClass().getProtectionDomain().getCodeSource().getLocation().getPath();
        System.out.println(classDirectory);
        String path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "resources" + File.separator + "NewFiles" + File.separator +resourcePath;
        System.out.println(Paths.get("/TxtForGame/" + resourcePath));
        if (!Files.exists(Path.of(path))) {
            try {
                Files.createFile(Path.of(path));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        System.out.println(path);

        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(path))){
            // Skriv transformasjonstypen
            String transformType = description.getTransforms().get(0) instanceof AffineTransform2D ? "Affine2D" : "Julia";
            writer.write(transformType);
            writer.newLine();

            // Skriv koordinatene for nedre venstre hjørne
            writer.write(description.getMinCoords().getX0() + ", " + description.getMinCoords().getX1());
            writer.newLine();

            // Skriv koordinatene for øvre høyre hjørne
            writer.write(description.getMaxCoords().getX0() + ", " + description.getMaxCoords().getX1());
            writer.newLine();

            // Skriv alle transformasjonene
            for (Transform2D transform : description.getTransforms()) {
                if (transform instanceof AffineTransform2D) {
                    AffineTransform2D affine = (AffineTransform2D) transform;
                    writer.write(affine.getA() + ", " + affine.getB() + ", " +
                            affine.getC() + ", " + affine.getD() + ", " +
                            affine.getE() + ", " + affine.getF());
                    writer.newLine();
                } else if (transform instanceof JuliaTransform) {
                    JuliaTransform julia = (JuliaTransform) transform;
                    writer.write(julia.getPoint().getRealPart() + ", " + julia.getPoint().getImaginaryPart());
                    writer.newLine();
                }
            }
        }
    }

}


/*
    public void writeToFile(ChaosGameDescription description, String resourcePath) throws IOException {
        URL resourceUrl = getClass().getResource(resourcePath);
        if (resourceUrl == null) {
            throw new FileNotFoundException("Resource not found: " + resourcePath);
        }
        Path path = Paths.get(resourceUrl.toURI());

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            // Skriv transformasjonstypen
            String transformType = description.getTransforms().get(0) instanceof AffineTransform2D ? "Affine2D" : "Julia";
            writer.write(transformType);
            writer.newLine();

            // Skriv koordinatene for nedre venstre hjørne
            writer.write(description.getMinCoords().getX0() + ", " + description.getMinCoords().getX1());
            writer.newLine();

            // Skriv koordinatene for øvre høyre hjørne
            writer.write(description.getMaxCoords().getX0() + ", " + description.getMaxCoords().getX1());
            writer.newLine();

            // Skriv alle transformasjonene
            for (Transform2D transform : description.getTransforms()) {
                if (transform instanceof AffineTransform2D) {
                    AffineTransform2D affine = (AffineTransform2D)transform;
                    writer.write(affine.getA() + ", " + affine.getB() + ", " +
                            affine.getC() + ", " + affine.getD() + ", " +
                            affine.getE() + ", " + affine.getF());
                    writer.newLine();
                } else if (transform instanceof JuliaTransform) {
                    JuliaTransform julia = (JuliaTransform) transform;
                    writer.write(julia.getPoint().getRealPart() + ", " + julia.getPoint().getImaginaryPart());
                    writer.newLine();
                }
            }
        } catch (URISyntaxException e) {
            throw new IOException("Invalid URL for the resource path", e);
        }
    }
*/
// Eventuelle andre hjelpemetoder eller logikk kan legges her

