package Model;

import se.mau.DA343A.VT26.assignment1.IGeographicFeatureMap;

import java.awt.image.BufferedImage;

/**
 * Represents a Woodland element in the Air Quality Simulator.
 * A Woodland reduces air quality by 5 at its grid location each time step,
 * with a lower bound of zero. It does not move and can only be placed on land.
 * Only one Woodland can occupy a given tile at a time.
 */
public class Woodland extends Element {

    /**
     * Constructs a Woodland at the given position.
     *
     * @param row the row coordinate of the woodland
     * @param column the column coordinate of the woodland
     * @param elementType the name of the element type
     * @param map the geographic feature map used for land and boundary checks
     * @param image the icon image representing the woodland on the map
     */
    public Woodland(int row, int column, String elementType, IGeographicFeatureMap map, BufferedImage image) {
        super(row, column, -5, 0, elementType, map, image);
    }
}