package com.isoftech.solutions;

import com.isoftech.solutions.model.Rover;
import com.isoftech.solutions.exception.InvalidGridSizeException;
import com.isoftech.solutions.exception.InvalidStartingPositionException;
import com.isoftech.solutions.exception.InvalidStartingDirectionException;
import com.isoftech.solutions.exception.InvalidRoverCommandException;

import java.util.List;
import java.util.Objects;

/**
 * Mars Rover Problem Solution
 * 
 * @author Mohamed Yusuff
 * @version 1.0
 * @since 2025-10-08
 */
public class MarsRover {

    public Rover findRoverCoordinates(int gridSize, int startX, int startY, char startDirection, String roverCommand) {
        validateInputAndThrow(gridSize, startX, startY, startDirection, roverCommand);
        int x = startX;
        int y = startY;
        char direction = String.valueOf(startDirection).toUpperCase().charAt(0);
        char[] commandArr = roverCommand.toCharArray();

        for (char command: commandArr) {
            switch (command) {
                case 'L': direction = turnLeft(direction); break;
                case 'R': direction = turnRight(direction); break;
                case 'M': {
                    if ('N' == direction && y < gridSize-1) y++;
                    else if ('S' == direction) y--;
                    else if ('E' == direction && x < gridSize-1) x++;
                    else if ('W' == direction) x--;
                    break;
                }
                default: throw new InvalidRoverCommandException("Invalid Command! Allowed values are: ['M', 'L', 'R']");
            }
        }
        return Rover.builder().xPosition(x).yPosition(y).lastFacingDirection(direction).build();
    }

    private char turnLeft(char direction) {
        return switch (direction) {
            case 'N' -> 'W';
            case 'E' -> 'N';
            case 'W' -> 'S';
            case 'S' -> 'E';
            default -> direction;
        };
    }

    private char turnRight(char direction) {
        return switch (direction) {
            case 'N' -> 'E';
            case 'E' -> 'S';
            case 'W' -> 'N';
            case 'S' -> 'W';
            default -> direction;
        };
    }

    private boolean hasValidRoverCommand(String roverCommand) {
        List<String> validRoverCommands = List.of("M", "L", "R");
        for (char command : roverCommand.toCharArray()) {
            if (!validRoverCommands.contains(String.valueOf(command))) {
                return false;
            }
        }
        return true;
    }

    private void validateInputAndThrow(int gridSize, int startX, int startY, char startDirection, String roverCommand) {
        if (gridSize <= 0) {
            throw new InvalidGridSizeException("Invalid Grid Size! Grid size must be 2 or more");
        }
        if (startX < 0 || startY < 0 || startX > gridSize-1 || startY > gridSize-1) {
            throw new InvalidStartingPositionException("Invalid Start Position! Position must be within [0," + (gridSize-1) + "]");
        }
        List<String> validDirections = List.of("N", "E", "W", "S");
        if (String.valueOf(startDirection).isBlank() || !validDirections.contains(String.valueOf(startDirection).toUpperCase())) {
            throw new InvalidStartingDirectionException("Invalid Starting Direction! Allowed values are: ['N', 'E', 'W', 'S']");
        }
        if (Objects.isNull(roverCommand) || roverCommand.isBlank() || !hasValidRoverCommand(roverCommand)) {
            throw new InvalidRoverCommandException("Invalid Command! Allowed values are: ['M', 'L', 'R']");
        }
    }
}