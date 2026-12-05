# Map-Editor

A beginner project to help me understand more about Java, GUI's, and running code in separate files. This program creates an environment where you can place and remove images on a flat 2D space.

<img width="580" height="587" alt="Screenshot 2026-12-04 225017" src="https://github.com/user-attachments/assets/a18600b0-4307-46e9-8837-11c5c9a9c165" />

# Requirements
- Install [Java](https://www.oracle.com/java/technologies/downloads/).

# Build and Run
Navigate to the project directory in any terminal.

For Linux/macOS environments, run:
```sh
./run.sh
```

For windows environments, run:
```cmd
run.bat
```

# Controls

- `Left Click` - Place the selected object (indicated by the image in the top left corner) <br/>
  - Left clicking in the top left corner will change the selected object <br/>
- `Right Click` - Remove the object closest to the mouse cursor <br/>
- `WASD` - Move the camera

# Saving and Loading

At the top of the window, there are two buttons "Save" and "Load" <br/>
- Clicking the "Save" button will save all the images in the environment (as well as there posistion) to a JSON file (called map.json) <br/>
  - You can only store one enviornment at a time <br/>
- Clicking the "Load" button will clear the current enviornment and load all the images stored in map.json into the program
