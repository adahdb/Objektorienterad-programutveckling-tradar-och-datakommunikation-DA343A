# Objektorienterad programutveckling, trådar och datakommunikation (DA343A)

Assignments from this course at Malmö University. The course continued object-oriented programming in Java with design patterns such as Builder, Factory and dependency injection, and added concurrent programming with threads, synchronization and timers, and network communication over TCP sockets with binary protocols.

The work builds up in three steps. Assignment 1 is a single-threaded simulation built around design patterns. Assignment 2 adds threads, with a simulated server on its own thread and a timer that polls it over a binary protocol while a shared, synchronized state handles pausing. The project combines both in a client and server system with one thread per connection, queues between the user interface and the network, security tokens and live charts. A workshop on thread safety, covering race conditions and `synchronized`, was also part of the course.

| Assignment | Folder | What it does |
|---|---|---|
| Assignment 1 | [assignment1-air-quality-simulator](assignment1-air-quality-simulator) | Air pollution simulation on a map, built with Builder, Factory and dependency injection |
| Assignment 2 | [assignment2-real-time-weather-map](assignment2-real-time-weather-map) | Live temperature map that polls a weather server on another thread |
| Project | [project-smart-plugs](project-smart-plugs) | Smart plug clients that send power use over TCP to a server with live charts |

Each assignment was built on a library from the course, which is copyrighted and not included here, so the code does not build without it.
