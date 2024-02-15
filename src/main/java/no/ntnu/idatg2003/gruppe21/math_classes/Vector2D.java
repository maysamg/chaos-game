package no.ntnu.idatg2003.gruppe21.math_classes;
public class Vector2D {
    private double x0;
    private double x1;

    public Vector2D(double x0, double x1) {
        this.x0 = x0;
        this.x1 = x1;
    }

    public double getX0() {
        return x0;
    }

    public double getX1() {
        return x1;
    }

    public Vector2D add(Vector2D other) {
        if (other == null) {
            throw new IllegalArgumentException("Argument for add cannot be null");
        }
        return new Vector2D(this.x0 + other.x0, this.x1 + other.x1);
    }

    public Vector2D subtract(Vector2D other) {
        if (other == null) {
            throw new IllegalArgumentException("Argument for subtract cannot be null");
        }
        return new Vector2D(this.x0 - other.x0, this.x1 - other.x1);
    }
}
/*public abstract class Vector2D {
    private double x0;
    private double x1;

    public Vector2D(double x0, double x1) {
        this.x0 = x0;
        this.x1 = x1;
    }

    public double getX0() {
        return x0;
    }

    public double getX1() {
        return x1;
    }

    public Vector2D add(Vector2D other) {
        return new Vector2D(this.x0 + other.x0, this.x1 + other.x1);
    }

    public Vector2D subtract(Vector2D other) {
        return new Vector2D(this.x0 - other.x0, this.x1 - other.x1);
    }

    // Kvadratroten metoden som allerede er gitt
    public abstract Complex sqrt();
}

 */
