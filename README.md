# Rock Generator

A Java-based procedural 3D rock generator that creates customizable rock models and exports them in GLB format.

## Overview

Rock Generator is a console application designed to generate procedural 3D rock models.

Users can customize several generation parameters, including size, roughness, geometric detail, random seed, number of rocks, and visual style.

Generated models can be exported as individual GLB files for use in external 3D applications such as Blender.

## Features

- Procedural 3D rock generation.
- Two rock styles:
    - Rounded
    - Faceted
- Customizable size, roughness, and detail level.
- Seed-based deterministic generation.
- Generation of multiple rocks in one operation.
- GLB model export.
- JSON-based settings persistence.
- Sorting generated rocks by size.
- Input validation and custom exception handling.

## Technologies

- Java 21
- Maven
- Jackson – JSON serialization and deserialization
- JUnit 5 – automated testing
- PlantUML – UML class diagram

## Requirements

- Java Development Kit (JDK) 21 or newer
- Apache Maven
- IntelliJ IDEA or another Java IDE (optional)

## Build and Run

Clone the repository:

```bash
git clone <https://github.com/HegedusDavid2005/RockGenerator.git>
cd rock-generator
```

Build the project and run the tests:

```bash
mvn clean test
```

Package the application:

```bash
mvn clean package
```

The application can be started by running the `hu.rockgenerator.Main` class from IntelliJ IDEA.

## Usage

When the application starts, a console menu is displayed:

```text
================================
       ROCK GENERATOR
================================

--- MAIN MENU ---
1. Generate rocks
2. Save current settings
3. Load settings
4. Exit
```

Select an option by entering its corresponding number.

### Generating Rocks

When generating rocks, the application asks for:

| Parameter | Description |
|---|---|
| Size | Overall size of the rock |
| Roughness | Surface irregularity (0.0–1.0) |
| Detail | Geometric detail level (1–6) |
| Random seed | Controls procedural randomness |
| Number of rocks | Number of models to generate |
| Style | Rounded or Faceted |

Each rock in a collection receives a sequential seed, allowing reproducible generation.

### Exporting Models

Generated rocks are automatically exported as separate GLB files into the `output/` directory.

Example:

```text
output/
├── rock_1.glb
├── rock_2.glb
└── rock_3.glb
```

### Saving and Loading Settings

The application supports saving generation settings to a JSON file.

- Select option 2 to save the current settings.
- Select option 3 to load previously saved settings.

Settings are stored in `settings.json`.

## Object-Oriented Design

The project demonstrates several object-oriented programming principles.

### Encapsulation

Class fields are private, and access is provided through constructors and getter methods. `RockSettings` validates its parameters during construction.

### Abstraction

The `RockShapeStrategy` interface defines a common contract for calculating rock surface variation.

### Inheritance and Polymorphism

`RoundedRockStrategy` and `FacetedRockStrategy` implement the same interface and provide different implementations of `calculateVariation()`.

The mesh builder uses the common interface to select the appropriate behavior at runtime.

### Collections and Generics

`RockCollection` manages generated rocks using a generic `List<Rock>` collection.

It also provides functionality for retrieving rocks sorted by size.

### Exception Handling

The custom unchecked exception `RockGenerationException` is used to report generation and persistence failures.

Input validation prevents invalid generation settings.

### Persistence

Generation settings are serialized to and deserialized from JSON using Jackson.

File operations use try-with-resources to ensure proper resource management.

## Design Pattern

### Strategy Pattern

The project uses the Strategy design pattern to support different rock generation styles.

**Main participants:**

- `RockShapeStrategy` – common strategy interface.
- `RoundedRockStrategy` – implements rounded surface variation.
- `FacetedRockStrategy` – implements faceted surface variation.
- `RockMeshBuilder` – selects and uses the appropriate strategy.

This design makes it possible to introduce additional rock styles without significantly changing the mesh generation algorithm.

## Project Structure

```text
src/
├── main/
│   └── java/
│       └── hu/rockgenerator/
│           ├── exception/
│           ├── exporter/
│           ├── model/
│           ├── persistence/
│           ├── strategy/
│           ├── Main.java
│           ├── RockGenerator.java
│           └── RockMeshBuilder.java
└── test/
    └── java/
        └── hu/rockgenerator/

docs/
├── class-diagram.puml
├── class-diagram.png
└── user-stories.md
```

## Documentation

Additional project documentation is available in the `docs/` directory:

- `class-diagram.png` – UML class diagram.
- `class-diagram.puml` – editable PlantUML source.
- `user-stories.md` – project user stories and acceptance criteria.

## Testing

The project includes automated unit tests using JUnit 5.

The tests cover important functionality such as:

- Rock settings validation.
- Rock collection operations and sorting.
- Procedural rock generation.
- Deterministic generation using random seeds.
- Settings persistence.

Run all tests with:

```bash
mvn test
```

## Known Limitations

- The application currently uses a console-based interface.
- Only Rounded and Faceted rock styles are implemented.
- Generated models are exported in GLB format.
- There is no built-in 3D preview.

## Development Workflow

The project uses Git for version control.

Recommended workflow for future development:
1. Create a separate branch for each feature or documentation update.
2. Make changes and commit them with descriptive commit messages.
3. Push the branch to GitHub.
4. Open a Pull Request to review the changes.
5. Merge the Pull Request into the main branch after review.

The main branch contains the latest stable version of the project.
