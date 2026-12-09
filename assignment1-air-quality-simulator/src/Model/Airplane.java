package Model;

import se.mau.DA343A.VT26.assignment1.CompassDirection;
import se.mau.DA343A.VT26.assignment1.IGeographicFeatureMap;
import se.mau.DA343A.VT26.assignment1.MovedOutOfGridException;

import java.awt.image.BufferedImage;
import java.util.Random;

/**
 * Represents an Airplane element in the Air Quality Simulator.
 * An Airplane emits +10 pollution at its grid location and moves 5 squares
 * in a fixed randomly chosen compass direction upon creation.
 * It can be placed and move on all tiles including water.
 */
public class Airplane extends Element {

    /** The fixed compass direction the airplane moves in throughout its lifetime. */
    private final CompassDirection compassDirection;

    /**
     * Constructs an Airplane at the given position with a randomly chosen fixed direction.
     *
     * @param row the row coordinate of the airplane
     * @param column the column coordinate of the airplane
     * @param elementType the name of the element type
     * @param map the geographic feature map used for boundary checks
     * @param image the icon image representing the airplane on the map
     */
    public Airplane(int row, int column, String elementType, IGeographicFeatureMap map, BufferedImage image) {
        super(row, column, 10, 5, elementType, map, image);
        CompassDirection[] compassDirection = getCompassDirections();
        Random random = getRandom();
        this.compassDirection = compassDirection[random.nextInt(compassDirection.length)];
    }

    /**
     * Moves the airplane 5 squares in its predetermined compass direction.
     * Throws {@link MovedOutOfGridException} if the airplane moves outside the grid boundaries.
     *
     * @throws MovedOutOfGridException if the airplane moves outside the grid
     */
    @Override
    public void moveElement() throws MovedOutOfGridException {
        int row = getRow();
        int column = getColumn();
        int tilesToMove = getTilesToMove();

        if (compassDirection == CompassDirection.NORTH) {
            row += tilesToMove;
            checkBounds(row, column);
            setRow(row);

        } else if (compassDirection == CompassDirection.EAST) {
            column += tilesToMove;
            checkBounds(row, column);
            setColumn(column);

        } else if (compassDirection == CompassDirection.SOUTH) {
            row -= tilesToMove;
            checkBounds(row, column);
            setRow(row);

        } else if (compassDirection == CompassDirection.WEST) {
            column -= tilesToMove;
            checkBounds(row, column);
            setColumn(column);
        }
    }
}