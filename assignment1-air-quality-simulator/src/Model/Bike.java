package Model;

import se.mau.DA343A.VT26.assignment1.IGeographicFeatureMap;

import java.awt.image.BufferedImage;

/**
 * Represents a Bike element in the Air Quality Simulator.
 * A Bike emits no pollution and moves 1 square in a random compass direction each time step.
 * It can only be placed and move on land tiles.
 */
public class Bike extends Element {

    /**
     * Constructs a Bike at the given position.
     *
     * @param row the row coordinate of the bike
     * @param column the column coordinate of the bike
     * @param elementType the name of the element type
     * @param map the geographic feature map used for land and boundary checks
     * @param image the icon image representing the bike on the map
     */
    public Bike(int row, int column, String elementType, IGeographicFeatureMap map, BufferedImage image) {
        super(row, column, 0, 1, elementType, map, image);
    }
}