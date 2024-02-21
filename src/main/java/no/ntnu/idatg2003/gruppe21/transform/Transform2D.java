package no.ntnu.idatg2003.gruppe21.transform;

import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;

/**
 * An interface for 2D transformations.
 */
public interface Transform2D {
    Vector2D transform(Vector2D point);
}
