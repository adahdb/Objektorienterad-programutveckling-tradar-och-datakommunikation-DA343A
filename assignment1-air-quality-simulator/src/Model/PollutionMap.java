package Model;

import Controller.Controller;
import View.AirQualityApp;
import se.mau.DA343A.VT26.assignment1.IPollutionMap;
import se.mau.DA343A.VT26.assignment1.ImageProvider;

import java.awt.image.BufferedImage;

/**
 * Represents the pollution map for the Air Quality Simulator.
 * Stores air quality values in a 2D grid and handles pollution diffusion
 * across the grid each time step.
 */
public class PollutionMap implements IPollutionMap {

    /** The width of the pollution grid. */
    private final double width;

    /** The height of the pollution grid. */
    private final double height;

    /** Provides the map background image. */
    private ImageProvider imageProvider;

    /** The 2D grid storing pollution values for each cell. */
    private double[][] pollutionGrid = new double[AirQualityApp.GRID_SIZE][AirQualityApp.GRID_SIZE];

    /**
     * Constructs a PollutionMap with the given image provider.
     * Initializes the pollution grid with all values set to zero.
     *
     * @param imageProvider the image provider used to retrieve the map background image
     */
    public PollutionMap(ImageProvider imageProvider) {
        this.height = AirQualityApp.GRID_SIZE;
        this.width = AirQualityApp.GRID_SIZE;
        this.imageProvider = imageProvider;
    }

    /**
     * Returns the width of the pollution grid.
     *
     * @return the grid width
     */
    @Override
    public double getWidth() {
        return width;
    }

    /**
     * Returns the height of the pollution grid.
     *
     * @return the grid height
     */
    @Override
    public double getHeight() {
        return height;
    }

    /**
     * Returns the pollution value at the given grid coordinates.
     *
     * @param i the row coordinate
     * @param i1 the column coordinate
     * @return the pollution value at the specified cell
     */
    @Override
    public double getPollution(int i, int i1) {
        return pollutionGrid[i][i1];
    }

    /**
     * Sets the pollution value at the given grid coordinates.
     *
     * @param i the row coordinate
     * @param i1 the column coordinate
     * @param v the pollution value to set
     */
    @Override
    public void setPollution(int i, int i1, double v) {
        pollutionGrid[i][i1] = v;
    }

    /**
     * Returns the map background image.
     *
     * @return the buffered image of the map
     */
    @Override
    public BufferedImage getMapBackgroundImage() {
        return imageProvider.getMapImage();
    }

    /**
     * Performs one step of pollution diffusion across the entire grid.
     * Each cell's new value is the average of itself and its up to four
     * neighbouring cells. Cells outside the boundary are treated as zero.
     * The old grid is replaced with the new diffused grid after calculation.
     */
    public void diffuse() {
        double[][] newGrid = new double[pollutionGrid.length][pollutionGrid.length];
        double newPollution = 0;
        for (int i = 0; i < pollutionGrid.length; i++) {
            for (int j = 0; j < pollutionGrid.length; j++) {
                newPollution = getPollution(i, j);
                if (i > 0) newPollution += pollutionGrid[i - 1][j];
                if (i < pollutionGrid.length - 1) newPollution += pollutionGrid[i + 1][j];
                if (j > 0) newPollution += pollutionGrid[i][j - 1];
                if (j < pollutionGrid.length - 1) newPollution += pollutionGrid[i][j + 1];
                newGrid[i][j] = newPollution / 5;
            }
        }
        pollutionGrid = newGrid;
    }
}