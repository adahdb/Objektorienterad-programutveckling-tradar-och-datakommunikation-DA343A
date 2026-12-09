package Controller;

import Model.Element;
import Model.ElementFactory;
import Model.PollutionMap;
import View.AirQualityApp;
import se.mau.DA343A.VT26.assignment1.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller class that manages the Air Quality Simulator.
 * Handles element creation, movement, and pollution updates.
 */
public class Controller {

    /** The pollution map containing air quality values for the grid. */
    private final PollutionMap pollutionMap;

    /** Provides images for elements and the map. */
    private final ImageProvider imageProvider;

    /** The geographic feature map used to check land and boundary tiles. */
    private final IGeographicFeatureMap map;

    /** Factory responsible for creating elements. */
    private ElementFactory elementFactory;

    /** List of all currently active elements in the simulation. */
    private ArrayList<Element> activeElements = new ArrayList<>();

    /**
     * Constructs the Controller and initializes all components of the simulation,
     * including the pollution map, geographic map, GUI, and element factory.
     */
    public Controller() {
        String[] elementSelectorTypeNames = {"Car","Bike", "Bus", "Woodland", "Airplane"};
        this.imageProvider = new ImageProvider();
        this.pollutionMap = new PollutionMap(imageProvider);
        GeographicFeatureMapBuilder geographicFeatureMapBuilder = new GeographicFeatureMapBuilder();
        geographicFeatureMapBuilder.setHeight(AirQualityApp.GRID_SIZE);
        geographicFeatureMapBuilder.setWidth(AirQualityApp.GRID_SIZE);
        map = geographicFeatureMapBuilder.build();
        AirQualityApp airQualityApp = new AirQualityApp(elementSelectorTypeNames, pollutionMap, this);
        airQualityApp.startGUIOnNewGUIThread();
        this.elementFactory = new ElementFactory(map, imageProvider);
    }

    /**
     * Returns the geographic feature map used to check land and boundary tiles.
     *
     * @return the geographic feature map
     */
    public IGeographicFeatureMap getMap() {
        return map;
    }

    /**
     * Handles a map click by attempting to create and place an element at the given coordinates.
     * Does nothing if a static element already occupies the tile.
     *
     * @param elementType the type of element to create
     * @param i the row coordinate of the click
     * @param i1 the column coordinate of the click
     */
    public void handleClick(String elementType, int i, int i1) {
        if (isTileOccupied(i, i1)) return;
        Element element = (Element) elementFactory.buildElement(elementType, i, i1);
        if (element != null) {
            activeElements.add(element);
        }
    }

    /**
     * Returns the list of all currently active elements in the simulation.
     *
     * @return list of active elements
     */
    public ArrayList<Element> getActiveElements() {
        return activeElements;
    }

    /**
     * Advances the simulation by one time step.
     * Moves all active elements, updates pollution values, removes out-of-bounds elements,
     * and runs the pollution diffusion process.
     */
    public void handleNextTimeStep() {
        List<Element> elementsToRemove = new ArrayList<>();
        double elementPollutionValue;
        double currentCellValue;

        for (Element element : activeElements) {
            try {
                elementPollutionValue = element.getPollution();
                currentCellValue = pollutionMap.getPollution(element.getRow(), element.getColumn());
                double newCellValue = currentCellValue + elementPollutionValue;
                if (newCellValue < 0) {
                    newCellValue = 0;
                }
                pollutionMap.setPollution(element.getRow(), element.getColumn(), newCellValue);
                element.moveElement();
            } catch (MovedOutOfGridException e) {
                System.out.println("Element Out Of Boundary");
                elementsToRemove.add(element);
            }
        }
        activeElements.removeAll(elementsToRemove);
        pollutionMap.diffuse();
    }

    /**
     * Checks whether a static element already occupies the given tile.
     *
     * @param row the row coordinate to check
     * @param column the column coordinate to check
     * @return true if a static element occupies the tile, false otherwise
     */
    public boolean isTileOccupied(int row, int column) {
        for (Element element : activeElements) {
            if ((element.getRow() == row) && (element.getColumn() == column) && (element.getTilesToMove() == 0)) {
                return true;
            }
        }
        return false;
    }
}