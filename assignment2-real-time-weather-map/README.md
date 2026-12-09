# Assignment 2: Real-time weather map

A map that shows live temperatures from weather sensors, written in Java with Swing. A simulated weather server runs on its own thread, and the program polls it twice a second over a binary protocol and draws the readings on the map, with a button to pause and resume. The assignment was about threads and communication between them.

## What the assignment required

The course provided the window, the map and a simulated `WeatherServer` where a day passes in 24 seconds. The server had to run on its own thread, and the program talks to it through data streams with a small binary protocol. It first asks for the list of sensors once, and then a timer asks every sensor for its current position and temperature and updates the map. Each message starts with a version and a message type, followed by the data.

Pausing had to keep the timer running and instead use a shared state object that both the pause button and the timer task use, so the two threads agree on whether it is paused. The server had to be closed when the program exits. A sequence diagram of the messages between the program and the server, with loops and a branch for the pause, was part of the hand-in. The rules banned `static` except for constants and `main`, nested classes and lambdas, extra libraries, catching `Exception` and generative AI.

## What was built

At start the program shows the window, starts the server on a new thread and asks it for the list of sensors. A `java.util.Timer` then runs a task every 500 ms that, unless paused, sends a query for each sensor, reads back its row, column and temperature, writes the value to the map and repaints it once per round. The pause state is a small class with synchronized methods, shared by the pause button's callback on the Swing thread and the timer thread. Closing the window closes the server. The sequence diagram shows the sensor list exchange followed by the polling loop and the pause branch.

## How it works

The code is in `src`. `Controller` starts the window and the server, reads the sensor list and starts the timer. `Model` holds the timer task `WeatherFetchTask`, the shared `PauseState`, the pause button handler and the entry point. `View/AppGUI` extends the course's window class and keeps the pause callbacks. The course library itself is not included in this repository.

## Language and tools

Java 23 with Swing, threads, `java.util.Timer` and data streams, written in IntelliJ IDEA, on top of the course's library.
