package com.sea.explorer.dto;

import com.sea.explorer.model.Direction;
import com.sea.explorer.model.Point;
import lombok.Data;

import java.util.List;

@Data
public class InitRequest {

    private int gridWidth;
    private int gridHeight;
    private List<Point> obstacles;
    private Point start;
    private Direction direction;

}
