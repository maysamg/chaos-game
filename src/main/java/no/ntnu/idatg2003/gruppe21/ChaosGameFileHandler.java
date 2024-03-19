package no.ntnu.idatg2003.gruppe21;

import no.ntnu.idatg2003.gruppe21.math_classes.Complex;
import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.transform.AffineTransform2D;
import no.ntnu.idatg2003.gruppe21.transform.JuliaTransform;
import no.ntnu.idatg2003.gruppe21.transform.Transform2D;

import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class ChaosGameFileHandler {

        public ChaosGameDescription readFromFile(String path) throws IOException {
            path = "C:\\Users\\lotte\\Lottes-bibliotek\\Programmering NTNU\\programmering 2\\Mappe 1\\chaos-game\\src\\main\\resources\\txtFiles\\test.txt";
            Path sanitizedPath = Paths.get(path).normalize().toAbsolutePath();
        try (Scanner scanner = new Scanner(new File(path))) {
            scanner.useLocale(Locale.ENGLISH);
            scanner.useDelimiter(",|\\n");

            String transformType = scanner.next();
            Vector2D minCoords = new Vector2D(scanner.nextDouble(), scanner.nextDouble());
            Vector2D maxCoords = new Vector2D(scanner.nextDouble(), scanner.nextDouble());

            List<Transform2D> transforms = new ArrayList<>();
            while (scanner.hasNext()) {
                String line = scanner.next();
                if (line.startsWith("#") || line.isEmpty()) {
                    continue;
                }
                String[] params = line.split(",");
                double[] doubleParams = new double[params.length];
                for (int i = 0; i < params.length; i++) {
                    doubleParams[i] = Double.parseDouble(params[i]);
                }
                if (transformType.equals("Affine2D")) {
                    transforms.add(new AffineTransform2D(doubleParams[0], doubleParams[1], doubleParams[2], doubleParams[3], doubleParams[4], doubleParams[5]));
                } else if (transformType.equals("Julia")) {
                    transforms.add(new JuliaTransform(new Complex(doubleParams[0], doubleParams[1]), (int) doubleParams[2]));
                }
            }

            return new ChaosGameDescription(transforms, minCoords, maxCoords);
        }
    }

    public void writeToFile(ChaosGameDescription description, String path) throws IOException {
        path = "C:\\Users\\lotte\\Lottes-bibliotek\\Programmering NTNU\\programmering 2\\Mappe 1\\chaos-game\\src\\main\\resources\\txtFiles\\test.txt";
        Path sanitizedPath = Paths.get(path).normalize().toAbsolutePath();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write(description.getTransforms().get(0) instanceof AffineTransform2D ? "Affine2D\n" : "Julia\n");
            writer.write(description.getMinCoords().getX0() + "," + description.getMinCoords().getX1() + "\n");
            writer.write(description.getMaxCoords().getX0() + "," + description.getMaxCoords().getX1() + "\n");

            for (Transform2D transform : description.getTransforms()) {
                if (transform instanceof AffineTransform2D) {
                    AffineTransform2D affine = (AffineTransform2D) transform;
                    writer.write(affine.getA() + "," + affine.getB() + "," + affine.getC() + "," + affine.getD() + "," + affine.getE() + "," + affine.getF() + "\n");
                } else if (transform instanceof JuliaTransform) {
                    JuliaTransform julia = (JuliaTransform) transform;
                    Complex point = julia.getPoint();
                    writer.write(point.getRealPart() + "," + point.getImaginaryPart() + "," + julia.getC() + "\n");
                }
            }
        }
    }
}