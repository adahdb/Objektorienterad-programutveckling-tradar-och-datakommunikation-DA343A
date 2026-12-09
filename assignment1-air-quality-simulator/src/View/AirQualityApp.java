package View;

import Controller.Controller;
import se.mau.DA343A.VT26.assignment1.AirQualityGUI;
import se.mau.DA343A.VT26.assignment1.IGeographicFeatureMap;
import se.mau.DA343A.VT26.assignment1.IPollutionMap;

import java.util.List;

/**
 * The main GUI class for the Air Quality Simulator.
 * Extends {@link AirQualityGUI} and connects user interactions
 * to the Controller for processing.
 */
public class AirQualityApp extends AirQualityGUI {

    /** The geographic feature map used for land and boundary checks. */
    private IGeographicFeatureMap map;

    /** The controller that handles all simulation logic. */
    private final Controller controller;

    /**
     * Constructs the AirQualityApp GUI with the given element types, pollution map and controller.
     *
     * @param elementSelectorTypeNames the names of element type shown in the dropdown selector
     * @param pollutionMap the pollution map used to visualize air quality on the map
     * @param controller the controller that handles simulation logic
     */
    public AirQualityApp(String[] elementSelectorTypeNames, IPollutionMap pollutionMap, Controller controller) {
        super(elementSelectorTypeNames, pollutionMap);
        this.controller = controller;
        this.map = controller.getMap();
    }

    /**
     * Called when the user clicks on the map.
     * Retrieves the selected element type and delegates element creation to the controller.
     *
     * @param i the row coordinate of the mouse click
     * @param i1 the column coordinate of the mouse click
     */
    @Override
    protected void mouseClickedOnMap(int i, int i1) {
        String elementType = getSelectedElementTypeLabel();
        controller.handleClick(elementType, i, i1);
        repaint();
    }

    /**
     * Called when the next time step button is clicked.
     * Delegates the time step logic to the controller and repaints the GUI.
     */
    @Override
    protected void buttonNextTimeStepClicked() {
        controller.handleNextTimeStep();
        repaint();
    }

    /**
     * Provides the list of active elements to be painted on the map.
     *
     * @return the list of currently active elements
     */
    @Override
    protected List provideElementIconsToPaint() {
        return controller.getActiveElements();
    }
}