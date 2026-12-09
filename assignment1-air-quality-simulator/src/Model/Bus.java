package Model;

import se.mau.DA343A.VT26.assignment1.IGeographicFeatureMap;

import java.awt.image.BufferedImage;

/**
 * Represents a Bus element in the Air Quality Simulator.
 * A Bus emits +1 pollution and moves 1 square in a random compass direction each time step.
 * It can only be placed and move on land tiles.
 */
public class Bus extends Element {

    /**
     * Constructs a Bus at the given position.
     *
     * @param row the row coordinate of the bus
     * @param column the column coordinate of the bus
     * @param elementType the name of the element type
     * @param map the geographic feature map used for land and boundary checks
     * @param image the icon image representing the bus on the map
     */
    public Bus(int row, int column, String elementType, IGeographicFeatureMap map, BufferedImage image) {
        super(row, column, 1, 1, elementType, map, image);
    }
}