package no.ntnu.idatg2003.gruppe21.math_classes;

public class Vector2D {
    private double x0;
    private double x1;

    /**
     * Konstruerer en ny Vector2D-instans.
     * @param x0 Den første komponenten i vektoren.
     * @param x1 Den andre komponenten i vektoren.
     */
    public Vector2D(double x0, double x1) {
        this.x0 = x0;
        this.x1 = x1;
    }

    /**
     * Henter den første komponenten i vektoren.
     * @return Den første komponenten x0.
     */
    public double getX0() {
        return x0;
    }

    /**
     * Henter den andre komponenten i vektoren.
     * @return Den andre komponenten x1.
     */
    public double getX1() {
        return x1;
    }

    /**
     * Legger sammen denne vektoren med en annen vektor.
     * @param other Vektoren som skal legges til denne vektoren.
     * @return Resultatet av addisjonen som en ny Vector2D.
     */
    public Vector2D add(Vector2D other) {
        return new Vector2D(this.x0 + other.x0, this.x1 + other.x1);
    }

    /**
     * Subtraherer en annen vektor fra denne vektoren.
     * @param other Vektoren som skal subtraheres fra denne vektoren.
     * @return Resultatet av subtraksjonen som en ny Vector2D.
     */
    public Vector2D subtract(Vector2D other) {
        return new Vector2D(this.x0 - other.x0, this.x1 - other.x1);
    }

    // Andre metoder kan legges til her etter behov, for eksempel multiplikasjon med skalar, normalisering, etc.
}