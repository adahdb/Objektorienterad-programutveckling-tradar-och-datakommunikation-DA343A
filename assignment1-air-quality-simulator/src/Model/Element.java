package Model;

import View.AirQualityApp;
import se.mau.DA343A.VT26.assignment1.CompassDirection;
import se.mau.DA343A.VT26.assignment1.IElement;
import se.mau.DA343A.VT26.assignment1.IGeographicFeatureMap;
import se.mau.DA343A.VT26.assignment1.MovedOutOfGridException;

import java.awt.image.BufferedImage;
import java.util.Random;

/**
 * Base class representing an element in the Air Quality Simulator.
 * Contains common attributes and behaviour shared by all elements such as
 * position, pollution value, movement, and boundary checking.
 */
public class Element implements IElement {

    /** The row position of the element on the grid. */
    private int row;

    /** The column position of the element on the grid. */
    private int column;

    /** The pollution value emitted by this element each time step. */
    private final int pollution;

    /** The number of tiles this element moves per time step. */
    private final int tilesToMove;

    /** The name of this element type. */
    private String name;

    /** The icon image representing this element on the map. */
    private final BufferedImage image;

    /** All available compass directions used for random movement. */
    private final CompassDirection[] compassDirections;

    /** Random number generator used for selecting movement direction. */
    private final Random random;

    /** The geographic feature map used for land and boundary checks. */
    private final IGeographicFeatureMap map;

    /**
     * Constructs an Element with the given attributes.
     *
     * @param row the row coordinate of the element
     * @param column the column coordinate of the element
     * @param pollution the pollution value emitted each time step
     * @param tilesToMove the number of tiles moved per time step
     * @param elementType the name of the element type
     * @param map the geographic feature map used for land and boundary checks
     * @param image the icon image representing the element on the map
     */
    public Element(int row, int column, int pollution, int tilesToMove, String elementType, IGeographicFeatureMap map, BufferedImage image) {
        this.row = row;
        this.column = column;
        this.pollution = pollution;
        this.tilesToMove = tilesToMove;
        this.name = elementType;
        this.image = image;
        this.compassDirections = CompassDirection.values();
        this.random = new Random();
        this.map = map;
    }

    /**
     * Moves the element one step in a random compass direction.
     * Throws {@link MovedOutOfGridException} if the element moves out of bounds or off land.
     *
     * @throws MovedOutOfGridException if the element moves outside the grid or onto water
     */
    public void moveElement() throws MovedOutOfGridException {
        CompassDirection[] compassDirection = getCompassDirections();
        Random random = getRandom();
        int row = getRow();
        int column = getColumn();
        int tilesToMove = getTilesToMove();
        int randomIndex = random.nextInt(compassDirection.length);

        if (compassDirection[randomIndex] == CompassDirection.NORTH) {
            row -= tilesToMove;
            checkBounds(row, column);
            checkIfOnLand(row, column);
            setRow(row);

        } else if (compassDirection[randomIndex] == CompassDirection.EAST) {
            column += tilesToMove;
            checkBounds(row, column);
            checkIfOnLand(row, column);
            setColumn(column);

        } else if (compassDirection[randomIndex] == CompassDirection.SOUTH) {
            row += tilesToMove;
            checkBounds(row, column);
            checkIfOnLand(row, column);
            setRow(row);

        } else if (compassDirection[randomIndex] == CompassDirection.WEST) {
            column -= tilesToMove;
            checkBounds(row, column);
            checkIfOnLand(row, column);
            setColumn(column);
        }
    }

    /**
     * Checks whether the given coordinates are within the grid boundaries.
     * Throws {@link MovedOutOfGridException} if they are not.
     *
     * @param row the row coordinate to check
     * @param col the column coordinate to check
     * @throws MovedOutOfGridException if the coordinates are outside the grid
     */
    protected void checkBounds(int row, int col) throws MovedOutOfGridException {
        if (row < 0 || row >= AirQualityApp.GRID_SIZE || col < 0 || col >= AirQualityApp.GRID_SIZE) {
            throw new MovedOutOfGridException();
        }
    }

    /**
     * Checks whether the given coordinates are on a land tile.
     * Throws {@link MovedOutOfGridException} if they are not.
     *
     * @param row the row coordinate to check
     * @param column the column coordinate to check
     * @throws MovedOutOfGridException if the coordinates are not on land
     */
    protected void checkIfOnLand(int row, int column) throws MovedOutOfGridException {
        if (!map.isLand(row, column)) {
            throw new MovedOutOfGridException();
        }
    }

    /**
     * Returns the icon image of this element.
     *
     * @return the buffered image representing this element
     */
    public BufferedImage getImage() {
        return image;
    }

    /**
     * Returns the geographic feature map used for land and boundary checks.
     *
     * @return the geographic feature map
     */
    public IGeographicFeatureMap getMap() {
        return map;
    }

    /**
     * Returns the random number generator used for movement direction selection.
     *
     * @return the random number generator
     */
    public Random getRandom() {
        return random;
    }

    /**
     * Returns all available compass directions.
     *
     * @return array of compass directions
     */
    public CompassDirection[] getCompassDirections() {
        return compassDirections;
    }

    /**
     * Returns the name of this element type.
     *
     * @return the element type name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of this element type.
     *
     * @param name the new element type name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the pollution value emitted by this element each time step.
     *
     * @return the pollution value
     */
    public int getPollution() {
        return pollution;
    }

    /**
     * Returns the icon image of this element.
     *
     * @return the buffered image representing this element
     */
    @Override
    public BufferedImage getIcon() {
        return image;
    }

    /**
     * Returns the current row position of this element.
     *
     * @return the row position
     */
    public int getRow() {
        return row;
    }

    /**
     * Sets the row position of this element.
     *
     * @param row the new row position
     */
    public void setRow(int row) {
        this.row = row;
    }

    /**
     * Returns the current column position of this element.
     *
     * @return the column position
     */
    public int getColumn() {
        return column;
    }

    /**
     * Sets the column position of this element.
     *
     * @param column the new column position
     */
    public void setColumn(int column) {
        this.column = column;
    }

    /**
     * Returns the number of tiles this element moves per time step.
     *
     * @return the number of tiles to move
     */
    public int getTilesToMove() {
        return tilesToMove;
    }
}