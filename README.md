## MarsRover

### Introduction
This repository contains a simple, readable Java implementation of the classic Mars Rover problem. The task models one or more rovers navigating a rectangular plateau on Mars, following a sequence of commands, and reporting their final positions and orientations.

### Problem Statement
- The plateau is a grid defined by its upper-right coordinates; the lower-left is assumed to be (0, 0).
- Each rover has:
  - An initial position (x, y)
  - An initial facing direction: one of N, E, S, W
- Each rover receives a command string consisting of the characters:
  - L: turn left 90°
  - R: turn right 90°
  - M: move forward one grid point in the direction it is currently facing
- Rovers do not leave the plateau bounds.

### Solution Overview
The solution parses the plateau boundary, initializes each rover with its starting state, then applies each command in order. Turning commands update only the rover's facing direction; moving commands update its position along the grid while respecting bounds. At the end of the command sequence, each rover prints its final (x, y, direction).

### Sample Input
```text
7 7
2 2 N
LMLMLMM
4 4 E
MMRMMRMRM
```

### Sample Input Explained
- First line `7 7`: plateau upper-right corner at (7, 7). The grid spans from (0,0) to (7,7).
- Second line `2 2 N`: Rover A starts at x=2, y=2 facing North.
- Third line `LMLMLMM`: Commands for Rover A.
- Fourth line `4 4 E`: Rover B starts at x=4, y=4 facing East.
- Fifth line `MMRMMRMRM`: Commands for Rover B.

### Sample Output
```text
3 1 E
5 3 N
```

### Sample Output Explained
- Rover A ends at (3, 1) facing East after a sequence of turns and moves.
- Rover B ends at (5, 3) facing North after moving and turning within bounds.

### Real-life Simulation
The Real-Life Simulation of the MarsRover problem is hosted here [Mars Rover Simulation](https://v0-mars-rover-simulation.vercel.app/) for better understanding of this problem.
