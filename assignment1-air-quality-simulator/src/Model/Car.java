package Model;

import se.mau.DA343A.VT26.assignment1.IGeographicFeatureMap;

import java.awt.image.BufferedImage;

/**
 * Represents a Car element in the Air Quality Simulator.
 * A Car emits +5 pollution at its grid location and moves 1 square
 * in a random compass direction each time step.
 * It can only be placed and move on land tiles.
 */
public class Car extends Element {

    /**
     * Constructs a Car at the given position.
     *
     * @param row the row coordinate of the car
     * @param column the column coordinate of the car
     * @param name the name of the element type
     * @param map the geographic feature map used for land and boundary checks
     * @param image the icon image representing the car on the map
     */
    public Car(int row, int column, String name, IGeographicFeatureMap map, BufferedImage image) {
        super(row, column, 5, 1, name, map, image);
    }
}