# Rock Generator – User Stories

## Project Overview

Rock Generator is a Java console application that allows users to generate procedural 3D rock models. Users can customize the size, roughness, detail level, random seed, number of rocks, and visual style. Generated models can be exported in GLB format, and generation settings can be saved and loaded between sessions.

## User Stories

### US-01 – Generate a Rock

**As a user,** I want to generate a 3D rock model so that I can use it in my 3D projects.

**Acceptance Criteria:**
- The application allows me to enter generation settings.
- The application generates a rock based on the provided settings.
- The generated rock contains vertices and triangular faces.

### US-02 – Customize Rock Properties

**As a user,** I want to customize the properties of a rock so that I can create different shapes.

**Acceptance Criteria:**
- I can specify the size of the rock.
- I can set the surface roughness.
- I can select the level of geometric detail.
- I can choose between Rounded and Faceted styles.

### US-03 – Generate Multiple Rocks

**As a user,** I want to generate multiple rocks in one operation so that I can create a collection of models efficiently.

**Acceptance Criteria:**
- I can specify how many rocks to generate.
- Each generated rock uses a different sequential random seed.
- All generated rocks are stored in a collection.

### US-04 – Reproduce Generated Results

**As a user,** I want to use a specific random seed so that I can reproduce the same rock geometry later.

**Acceptance Criteria:**
- I can enter a random seed before generation.
- Using the same settings and seed produces the same geometry.
- Each rock in a batch receives its own sequential seed.

### US-05 – Export Rocks

**As a user,** I want to export generated rocks as GLB files so that I can use them in external 3D applications.

**Acceptance Criteria:**
- Each generated rock is exported into a separate GLB file.
- Exported files are placed in the output directory.
- Export failures are handled and reported to the user.

### US-06 – Save Generation Settings

**As a user,** I want to save my current generation settings so that I do not have to enter them again later.

**Acceptance Criteria:**
- I can save the current settings to a JSON file.
- The saved file contains all generation parameters.
- Saving invalid or unavailable settings is prevented.

### US-07 – Load Generation Settings

**As a user,** I want to load previously saved settings so that I can reuse an earlier configuration.

**Acceptance Criteria:**
- I can load settings from the JSON file.
- The application restores all saved generation parameters.
- Loading failures are reported to the user.

### US-08 – Handle Invalid Input

**As a user,** I want the application to validate my input so that invalid settings do not cause unexpected failures.

**Acceptance Criteria:**
- Invalid numerical values are rejected.
- Invalid rock styles are rejected.
- Generation and persistence errors are handled with meaningful messages.

### US-09 – Sort Generated Rocks

**As a user,** I want to retrieve rocks sorted by size so that I can organize generated models more easily.

**Acceptance Criteria:**
- The application provides a method to retrieve rocks sorted by their size.
- Sorting does not modify the original collection order.

## Main Application Workflow

1. Start the application.
2. Select the rock generation option.
3. Enter the desired generation settings.
4. Generate one or more rocks.
5. Export the generated models as GLB files.
6. Optionally save the current settings for future use.

## Known Limitations

- The application currently provides a console-based interface.
- Only Rounded and Faceted rock styles are supported.
- Generated models are exported in GLB format.
- The application does not currently provide a graphical preview of generated rocks.