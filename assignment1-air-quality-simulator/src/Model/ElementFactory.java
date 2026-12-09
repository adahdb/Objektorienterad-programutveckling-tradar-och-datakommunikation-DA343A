package Model;

import se.mau.DA343A.VT26.assignment1.IElement;
import se.mau.DA343A.VT26.assignment1.IGeographicFeatureMap;
import se.mau.DA343A.VT26.assignment1.ImageProvider;

/**
 * Factory class responsible for creating elements in the Air Quality Simulator.
 * Validates placement rules before creating an element and returns null if
 * the element cannot be placed at the given location.
 */
public class ElementFactory {

    /** The geographic feature map used to validate element placement. */
    private final IGeographicFeatureMap map;

    /** Provides images for each element type. */
    private final ImageProvider imageProvider;

    /**
     * Constructs an ElementFactory with the given geographic map and image provider.
     *
     * @param map the geographic feature map used for placement validation
     * @param imageProvider the image provider used to retrieve element icons
     */
    public ElementFactory(IGeographicFeatureMap map, ImageProvider imageProvider) {
        this.map = map;
        this.imageProvider = imageProvider;
    }

    /**
     * Creates and returns an element of the specified type at the given position.
     * Returns null if the element cannot be placed at the given location.
     * Airplanes can be placed on any tile, all other elements require a land tile.
     *
     * @param elementType the type of element to create
     * @param row the row coordinate where the element will be placed
     * @param column the column coordinate where the element will be placed
     * @return a new element of the specified type, or null if placement is invalid
     */
    public IElement buildElement(String elementType, int row, int column) {
        if (!elementType.equals("Airplane") && !map.isLand(row, column)) return null;

        switch (elementType) {
            case "Car": return new Car(row, column, elementType, map, imageProvider.getCarImage());
            case "Bike": return new Bike(row, column, elementType, map, imageProvider.getBikeImage());
            case "Bus": return new Bus(row, column, elementType, map, imageProvider.getBusImage());
            case "Woodland": return new Woodland(row, column, elementType, map, imageProvider.getTreesImage());
            case "Airplane": return new Airplane(row, column, elementType, map, imageProvider.getAirPlaneImage());
            default: return null;
        }
    }
}