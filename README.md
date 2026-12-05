# OceanFleet

**Vessel Performance Management System**  
*A Java console application demonstrating object-oriented programming and the Java Collections Framework.*

## Overview

OceanFleet is a vessel performance management application developed for the fictional marine research organization OceanFleet Analytics. It enables users to register vessel records, retrieve a vessel by its unique identifier, and identify vessels with the highest average speed.

The application is implemented in Java using an in-memory `List<Vessel>`. It follows a layered structure that separates data representation, business logic, and user interaction. Average vessel speeds are expressed in knots.

## Features

- **Vessel registration:** Record a vessel's ID, name, average speed, and type.
- **Vessel lookup:** Retrieve a vessel by its case-sensitive ID.
- **Performance analysis:** Identify all vessels that share the highest average speed.
- **Dynamic record storage:** Maintain vessel objects in an `ArrayList`.
- **Console interface:** Accept and display records through standard input and output.
- **Modular implementation:** Separate the model, utility operations, and user interface.
- **Automated tests:** Test core utility operations using JUnit 5.

> **Scope:** Records are stored in memory and are not retained after the application exits. The current implementation does not include a database or graphical interface.

## Technologies

| Technology | Purpose |
| --- | --- |
| Java 17 | Application development |
| Java Collections Framework | In-memory vessel record storage |
| Apache Maven | Build and dependency management |
| JUnit 5 | Unit testing |

## Project Structure

```text
OceanFleet/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/java/com/oceanfleet/
    │   ├── model/
    │   │   └── Vessel.java
    │   ├── util/
    │   │   └── VesselUtil.java
    │   └── ui/
    │       └── UserInterface.java
    └── test/java/com/oceanfleet/
        └── util/
            └── VesselUtilTest.java
```

### Main Components

| Component | Responsibility |
| --- | --- |
| `Vessel` | Represents a vessel using private attributes, constructors, getters, and setters. |
| `VesselUtil` | Manages vessel records and provides lookup and performance-analysis methods. |
| `UserInterface` | Processes console input and displays the results of vessel operations. |
| `VesselUtilTest` | Verifies the expected behavior of utility operations. |

## Functional Requirements and Use Cases

| Use Case | Description | Implementation |
| --- | --- | --- |
| UC1 | Define the vessel data model | `Vessel` class |
| UC2 | Add vessel performance records to a list | `addVesselPerformance(Vessel)` |
| UC3 | Retrieve a vessel by ID | `getVesselById(String)` |
| UC4 | Retrieve vessels with the maximum average speed | `getHighPerformanceVessels()` |
| UC5 | Integrate console-based user interaction | `UserInterface` class |
| UC6 | Apply OOP principles and separation of concerns | Model, utility, and UI packages |

### Data Model

Each vessel contains the following attributes:

| Attribute | Type | Description |
| --- | --- | --- |
| `vesselId` | `String` | Unique identifier used for vessel lookup |
| `vesselName` | `String` | Name of the vessel |
| `averageSpeed` | `double` | Average speed in knots |
| `vesselType` | `String` | Classification of the vessel |

The `Vessel` class provides a no-argument constructor, a four-argument constructor, and getter and setter methods for all attributes.

## Prerequisites

Ensure the following tools are available:

- Java Development Kit (JDK) 17 or newer
- Apache Maven
- A terminal or Java-compatible IDE, such as Visual Studio Code or IntelliJ IDEA

Verify the installations:

```bash
java -version
mvn -version
```

## Installation and Execution

### 1. Clone the Repository

After publishing this project to GitHub, clone your repository:

```bash
git clone https://github.com/YOUR_USERNAME/OceanFleet.git
cd OceanFleet
```

Replace `YOUR_USERNAME` with your GitHub username. If working locally, open the project directory directly instead.

### 2. Compile and Run Tests

```bash
mvn clean test
```

This command compiles the source files and runs the JUnit tests.

### 3. Run the Application

```bash
java -cp target/classes com.oceanfleet.ui.UserInterface
```

## Input and Output

The program first requests the number of vessel records. Each record must then be entered in this format:

```text
vesselId:vesselName:averageSpeed:vesselType
```

For example:

```text
V001:Sea King:25.5:Cargo
```

Once all records have been entered, the program requests a vessel ID. It displays the corresponding vessel if found, or a not-found message otherwise. Finally, it displays all vessels with the highest average speed.

### Example 1: Vessel Found

**Input**

```text
3
V001:Sea King:25.5:Cargo
V002:Ocean Star:18.0:Tanker
V003:Wave Rider:22.3:Cruise
V001
```

**Expected console output (excluding user-entered input)**

```text
Enter the number of vessels to be added
Enter vessel details
Enter the Vessel Id to check speed
V001 | Sea King | Cargo | 25.5 knots
High performance vessels are
V001 | Sea King | Cargo | 25.5 knots
```

### Example 2: Vessel Not Found and Tied Maximum Speed

**Input**

```text
3
V001:Sea King:25.5:Cargo
V002:Ocean Star:18.0:Tanker
V003:Wave Rider:25.5:Cruise
V004
```

**Expected console output (excluding user-entered input)**

```text
Enter the number of vessels to be added
Enter vessel details
Enter the Vessel Id to check speed
Vessel Id V004 not found.
High performance vessels are
V001 | Sea King | Cargo | 25.5 knots
V003 | Wave Rider | Cruise | 25.5 knots
```

**Note:** Vessel IDs are case-sensitive. For example, `V001` and `v001` are treated as different identifiers.

## Implementation Details

### Vessel Lookup

`getVesselById(String vesselId)` searches the list sequentially and returns the first vessel whose ID matches the supplied value. If no match is found, the method returns `null`.

### High-Performance Vessel Identification

`getHighPerformanceVessels()` traverses the list, tracks the maximum observed average speed, and collects vessels matching that speed. When a higher speed is encountered, the previously collected results are replaced. If multiple vessels share the maximum speed, all are returned.

| Operation | Time Complexity |
| --- | --- |
| Add vessel | Amortized `O(1)` |
| Search by vessel ID | `O(n)` |
| Find highest-speed vessels | `O(n)` |

Here, `n` represents the number of stored vessel records. High-performance vessel retrieval may require up to `O(n)` additional space for its result list.

## Testing

JUnit tests are located in:

```text
src/test/java/com/oceanfleet/util/VesselUtilTest.java
```

To run the test suite independently:

```bash
mvn test
```

The application can also be verified manually using the two provided input scenarios. Test results should be confirmed locally before submission.

## Object-Oriented Design

The application demonstrates the following concepts:

- **Encapsulation:** Vessel attributes are private and accessed through public methods.
- **Abstraction:** The user interface invokes utility methods without managing collection operations directly.
- **Separation of concerns:** The model, utility, and interface are organized into distinct classes and packages.
- **Modularity and reusability:** Vessel management operations can be used independently of the console interface.
- **Java Collections:** A list supports dynamic storage and sequential traversal of vessel objects.

## Potential Enhancements

The following improvements are outside the current project scope:

- Validate malformed records, negative speeds, and duplicate IDs.
- Update and delete existing vessel records.
- Sort vessels by speed or filter them by type.
- Persist data using files or a database.
- Provide a graphical interface or REST API.

## Project Purpose

OceanFleet is an educational project intended to demonstrate Java classes and objects, encapsulation, collections, searching and filtering, console input handling, unit testing, and maintainable application structure.
