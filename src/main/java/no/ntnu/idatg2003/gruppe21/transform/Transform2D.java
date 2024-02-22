package no.ntnu.idatg2003.gruppe21.transform;

import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;

/**
 * <h2>Transform2D interface</h2>
 * <p>This interface represent <u>Vector2D</u>
 * which means that this class have the possibility to use the methods from the superclass </p>
 * <p><b>Usage:</b></p>
 * <pre>
 *     This interface is used to transform a 2D point.
 *     The interface is implemented by classes that represent 2D transformations. such as
 */
public interface  Transform2D {
    public abstract Vector2D transform(Vector2D point);



}
