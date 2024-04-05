

package no.ntnu.idatg2003.gruppe21;

import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.math_classes.Matrix2x2;
import no.ntnu.idatg2003.gruppe21.transform.AffineTransform2D;

public class ChaosCanvas {
    private int[][] canvas;
    private int width;
    private int height;
    private Vector2D minCoords;
    private Vector2D maxCoords;
    private AffineTransform2D transformCoordsToIndices;
    private boolean[][] grid;

    public ChaosCanvas(int width, int height, Vector2D minCoords, Vector2D maxCoords) {
        this.grid = new boolean[width][height];
        this.width = width;
        this.height = height;
        this.canvas = new int[width][height];
        this.minCoords = minCoords;
        this.maxCoords = maxCoords;

        double scaleX = (width - 1) / (maxCoords.getX0() - minCoords.getX0());
        double scaleY = (height - 1) / (maxCoords.getX1() - minCoords.getX1());
        double translateX = -minCoords.getX0();
        double translateY = -minCoords.getX1();

        Matrix2x2 matrix = new Matrix2x2(scaleX, 0, 0, scaleY);
        Vector2D vector = new Vector2D(translateX, translateY);
        this.transformCoordsToIndices = new AffineTransform2D(matrix, vector);
    }

/*
package no.ntnu.idatg2003.gruppe21;

import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.transform.AffineTransform2D;

public class ChaosCanvas {
    private int[][] canvas;
    private int width;
    private int height;
    private Vector2D minCoords;
    private Vector2D maxCoords;
    private AffineTransform2D transformCoordsToIndices;
    private boolean[][] grid;

    public ChaosCanvas(int width, int height, Vector2D minCoords, Vector2D maxCoords) {
        this.grid = new boolean[width][height];
        this.width = width;
        this.height = height;
        this.canvas = new int[width][height];
        this.minCoords = minCoords;
        this.maxCoords = maxCoords;


        double scaleX = (width - 1) / (maxCoords.getX0() - minCoords.getX0());
        double scaleY = (height - 1) / (maxCoords.getX1() - minCoords.getX1());
        double translateX = -minCoords.getX0();
        double translateY = -minCoords.getX1();

        this.transformCoordsToIndices = new AffineTransform2D(scaleX, 0, 0, scaleY, translateX, translateY);


    }

 */

    public void putPixel(Vector2D point) {
        Vector2D index = transformCoordsToIndices.transform(point);
        int i = (int) Math.round(index.getX0());
        int j = (int) Math.round(index.getX1());
        if (i >= 0 && i < width && j >= 0 && j < height) {
            canvas[i][j]++;
            grid[i][j] = true;
        }
    }

    public int getMaxValue() {
        int max = 0;
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                if (canvas[i][j] > max) {
                    max = canvas[i][j];
                }
            }
        }
        return max;
    }

    public void clear() {
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                canvas[i][j] = 0;
            }
        }
    }
    public int getHeight() {
        // Returner høyden av canvaset, som sannsynligvis er antallet rader i din 2D-tabell.
        return height; // Hvis 'height' er navnet på variabelen som holder på høyden.
    }

    public int getWidth() {
        // Returner bredden av canvaset, som sannsynligvis er antallet kolonner i din 2D-tabell.
        return width; // Hvis 'width' er navnet på variabelen som holder på bredden.
    }

    public int getValueAt(int i, int j) {
        // Returner verdien på canvaset ved de gitte indeksene.
        // Sørg for å gjøre en gyldighetssjekk for indeksene i og j før du henter ut verdien for å unngå ArrayIndexOutOfBoundsException.
        if (i >= 0 && i < height && j >= 0 && j < width) {
            return canvas[i][j]; // Hvis 'canvas' er navnet på din 2D-tabell av piksler.
        } else {
            // Håndter muligheten for ugyldige indekser, for eksempel ved å returnere en standardverdi eller kaste en egen Exception.
            return 0; // Eller håndter feilen på en annen passende måte.
        }
    }

    public boolean[][] getGrid() {
        return grid;
    }

    public void setGrid(boolean[][] grid) {
        this.grid = grid;
    }
}
