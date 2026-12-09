# Assignment 1: Air quality simulator

An interactive simulation of air pollution over the Öresund region, written in Java with Swing. Cars, buses, bikes, airplanes and woodland are placed on a map, and each time step they move, add or remove pollution, and the pollution spreads to neighbouring cells. The assignment was about object-oriented design and design patterns.

## What the assignment required

The course provided a library with the window, the map and the interfaces, and the task was to build the simulation on top of it. The pollution is a grid of numbers that never goes below zero. Each element type has its own behaviour. A car adds pollution and moves one cell in a random direction on land, a bike moves without polluting, an airplane flies five cells at a time in a fixed random direction and pollutes more, woodland stands still and removes pollution, and the bus was left for the student to define. An element that leaves the map has to be removed through an exception that is caught and reported. After the elements have acted, the pollution spreads by replacing each cell with the average of itself and its four neighbours.

The design had to use three patterns. The map of land and water is built with the course's Builder, the elements are created by a Factory written by the student, which refuses to place an element where it cannot be, and the shared image provider is handed to the classes through their constructors as dependency injection. The rules also banned `static` except for constants and `main`, `switch` or `instanceof` for element-specific behaviour, catching `Exception`, and generative AI. Javadoc was required for the public parts of at least one element.

## What was built

Clicking the map places the element chosen in a dropdown, through the factory, which refuses land elements on water and does not place anything on a cell that already has woodland. Each press of the step button lets every element add its pollution at its cell and then move, removes the elements that left the map, and spreads the pollution into a new grid that replaces the old one.

All element types share one abstract `Element` class with the random movement and the checks for the map edge and for land, and the subclasses only differ in how much they pollute and how far they move. The airplane overrides the movement to keep its direction and fly over water. A land element whose next step would end on water stays where it is. Javadoc was generated for the code, and a class diagram shows the design.

## How it works

The code is in `src`. `Controller` creates the map, the pollution grid, the factory and the window, and runs a time step. `Model` holds `Element` and its subclasses `Car`, `Bus`, `Bike`, `Airplane` and `Woodland`, the `ElementFactory` and the `PollutionMap`. `View/AirQualityApp` extends the course's window class and passes clicks and button presses to the controller. The course library itself is not included in this repository.

## Language and tools

Java 23 with Swing, written in IntelliJ IDEA, on top of the course's library.
