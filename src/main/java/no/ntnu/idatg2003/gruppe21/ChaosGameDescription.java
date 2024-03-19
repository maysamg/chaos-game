package no.ntnu.idatg2003.gruppe21;

import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.transform.AffineTransform2D;
import no.ntnu.idatg2003.gruppe21.transform.Transform2D;

import java.util.List;
import java.util.stream.Collectors;

public class ChaosGameDescription {
    private List<Transform2D> transforms;
    private Vector2D minCoords;
    private Vector2D maxCoords;

    public ChaosGameDescription(List<Transform2D> transforms, Vector2D minCoords, Vector2D maxCoords) {
        this.transforms = transforms;
        this.minCoords = minCoords;
        this.maxCoords = maxCoords;
    }

    public List<Transform2D> getTransforms() {
        return transforms;
    }

    public Vector2D getMinCoords() {
        return minCoords;
    }

    public Vector2D getMaxCoords() {
        return maxCoords;
    }

    public String toFileFormat() {
        StringBuilder sb = new StringBuilder();
        sb.append("Affine2D\n");
        sb.append(minCoords.getX0() + "," + minCoords.getX1() + "\n");
        sb.append(maxCoords.getX0() + "," + maxCoords.getX1() + "\n");

        for (Transform2D transform : transforms) {
            AffineTransform2D affine = (AffineTransform2D) transform;
            sb.append(affine.getA() + "," + affine.getB() + "," + affine.getC() + "," + affine.getD() + "," + affine.getE() + "," + affine.getF() + "\n");
        }

        return sb.toString();
    }

    public static ChaosGameDescription fromFileFormat(String fileContent) {
        String[] lines = fileContent.split("\n");
        Vector2D minCoords = new Vector2D(Double.parseDouble(lines[1].split(",")[0]), Double.parseDouble(lines[1].split(",")[1]));
        Vector2D maxCoords = new Vector2D(Double.parseDouble(lines[2].split(",")[0]), Double.parseDouble(lines[2].split(",")[1]));

        List<Transform2D> transforms = java.util.stream.IntStream.range(3, lines.length)
                .mapToObj(i -> {
                    String[] params = lines[i].split(",");
                    return new AffineTransform2D(Double.parseDouble(params[0]), Double.parseDouble(params[1]), Double.parseDouble(params[2]), Double.parseDouble(params[3]), Double.parseDouble(params[4]), Double.parseDouble(params[5]));
                })
                .collect(Collectors.toList());

        return new ChaosGameDescription(transforms, minCoords, maxCoords);
    }
}