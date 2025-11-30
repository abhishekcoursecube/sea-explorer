package com.sea.explorer.dto;

import com.sea.explorer.model.Direction;
import com.sea.explorer.model.Point;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class ProbeStatus {

    private Point position;
    private Direction direction;

    private List<Point> visited;


}
