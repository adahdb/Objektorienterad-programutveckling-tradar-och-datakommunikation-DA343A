# Project: SmartPlugs

A client and server system for smart power plugs, written in Java. Each client window stands for an electrical appliance whose power use is set with a slider, and the values are sent over TCP to a server that shows the power use of every appliance and the total in live charts.

## What the assignment required

The clients are Swing windows, one per appliance, with a slider up to the appliance's maximum power, for example 15 W for an LED bulb and 1000 W for a microwave. A change on the slider puts the new value in a queue, and a separate worker thread connects to the server and sends the values from the queue. The first thing a client sends is a security token made with the course's `SecurityTokens` class and a project ID, followed by the appliance's name and its starting value. The server checks the token and disconnects the client if it is invalid, and also disconnects clients that send bad data.

The server uses the course's window and socket classes, handles each connection on its own thread, and keeps the current value of each appliance in a thread-safe structure. A Swing timer adds each appliance's value to its live chart once a second and updates the total. Connections and disconnections had to be logged in the server window, and disconnects and reconnects handled sensibly, for example by continuing on the original chart line. An activity diagram of how the server handles a connection was part of the hand-in.

## What was built

The client starts with a window where the user picks an appliance among a microwave, laptop, refrigerator, TV, desktop computer and LED bulb, and each choice opens its own window with a picture, a slider and the current wattage. Every appliance has its own queue and worker thread, which tries to connect to the server every two seconds until it succeeds. Once connected it sends the token, name, ID and starting value with a `DataOutputStream`, and then one number for each new slider value. Closing an appliance window closes its connection.

The server listens on port 5555 and gives every connection its own thread. It checks the token, reads the appliance's details, logs the connection and keeps reading new values until the client disconnects. The appliances are kept in a `ConcurrentHashMap` keyed by name and ID. A client that reconnects continues on its original chart line, a second client with the same name and ID gets its own entry, and a disconnected appliance drops to 0 W. Once a second a Swing timer adds every appliance's current value to its chart and sets the total, which the course's window shows as line charts and a gauge.

## How it works

The code is in `src`, split into a client and a server, each with its own controller, model and network parts. On the client, `Controller` keeps the appliances, windows and workers, `View` holds the setup window and the appliance windows, and `Net/ApplianceWorker` sends the values. On the server, `Net/Server` accepts connections, `Net/ClientConnectionWorker` handles one client, and `Controller/ServerController` keeps the appliances, the log and the timer. The pictures of the appliances are in `resources`, and the activity diagram is in `activity-diagram.png`. The course library and JFreeChart, which the course's server window uses for the charts, are not included in this repository, and the project ID for the tokens is a placeholder.

## Language and tools

Java 23 with Swing, sockets, data streams and threads, written in IntelliJ IDEA, on top of the course's library and JFreeChart.
