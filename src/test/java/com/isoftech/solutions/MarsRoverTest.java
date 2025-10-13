package com.isoftech.solutions;

import com.isoftech.solutions.exception.*;
import com.isoftech.solutions.model.Rover;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;
import java.util.stream.Stream;

/**
 * Test cases for Mars Rover Problem Solution
 * 
 * @author Mohamed Yusuff
 * @version 1.0
 * @since 2025-10-08
 */
class MarsRoverTest {

    private MarsRover marsRover;

    @BeforeEach
    void setUp() {
        marsRover = new MarsRover();
    }
    
    @AfterEach
    void tearDown() {
        marsRover = null;
    }

    @Test
    void test1_invalidGridSizeThrowsException() {
        assertThrows(InvalidGridSizeException.class,
                () -> marsRover.executeCommandAndFindRoverCoordinates(0, 0, 0, 'N', "M"));
    }

    @Test
    void test2_startingOutsideGridThrowsException() {
        assertThrows(InvalidStartingPositionException.class,
                () -> marsRover.executeCommandAndFindRoverCoordinates(3, 3, 0, 'E', "M"));
    }

    @Test
    void test3_invalidStartingDirectionThrowsException() {
        assertThrows(InvalidStartingDirectionException.class,
                () -> marsRover.executeCommandAndFindRoverCoordinates(5, 0, 0, 'X', "M"));
    }

    @Test
    void test4_invalidCommandThrowsException() {
        assertThrows(InvalidRoverCommandException.class,
                () -> marsRover.executeCommandAndFindRoverCoordinates(5, 0, 0, 'N', "MXM"));
    }

    @ParameterizedTest
    @MethodSource("provideRoverScenarios")
    void test5_executeCommandAndFindRoverCoordinates_combinedScenarios(int gridSize,
                                                                       int startX,
                                                                       int startY,
                                                                       char startDirection,
                                                                       String command,
                                                                       String expectedPosition) {
        Rover rover = marsRover.executeCommandAndFindRoverCoordinates(gridSize, startX, startY, startDirection, command);
        assertNotNull(rover);
        assertEquals(expectedPosition, rover.getCurrentPosition());
        System.out.println("test5_findRoverCoordinates_combinedScenarios: Rover Position -> " + rover.getCurrentPosition());
    }

    static Stream<Arguments> provideRoverScenarios() {
        return Stream.of(
                Arguments.of(3, 0, 0, 'E', "MMLMM", "[2, 2, N]"), // former test5
                Arguments.of(6, 1, 2, 'N', "LMLMLMLMM", "[1, 3, N]"), // former test6
                Arguments.of(6, 3, 3, 'E', "MMRMMRMRRM", "[5, 1, E]") // former test7
        );
    }

    @Test
    void test6_rotationOnlyShouldReturnToSameDirectionAfterFullCycle() {
        Rover rover = marsRover.executeCommandAndFindRoverCoordinates(5, 2, 2, 'N', "RRRR");
        assertNotNull(rover);
        assertEquals("[2, 2, N]", rover.getCurrentPosition());
        System.out.println("test8_rotationOnlyShouldReturnToSameDirectionAfterFullCycle: Rover Position -> " + rover.getCurrentPosition());
    }

    @Test
    void test7_movementBlockedAtEasternBoundary() {
        Rover rover = marsRover.executeCommandAndFindRoverCoordinates(3, 2, 1, 'E', "M");
        assertNotNull(rover);
        assertEquals("[2, 1, E]", rover.getCurrentPosition());
        System.out.println("test9_movementBlockedAtEasternBoundary: Rover Position -> " + rover.getCurrentPosition());
    }

    @Test
    void test8_movementBlockedAtNorthernBoundary() {
        Rover rover = marsRover.executeCommandAndFindRoverCoordinates(3, 0, 2, 'N', "M");
        assertNotNull(rover);
        assertEquals("[0, 2, N]", rover.getCurrentPosition());
        System.out.println("test10_movementBlockedAtNorthernBoundary: Rover Position -> " + rover.getCurrentPosition());
    }
}