package com.isoftech.solutions.model;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@Builder
public class Rover {
    private int xPosition;
    private int yPosition;
    private char lastFacingDirection;

    public String getCurrentPosition() {
        return "[" + xPosition + ", " + yPosition + ", " + lastFacingDirection + "]";
    }
}
