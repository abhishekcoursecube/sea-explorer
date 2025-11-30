package com.sea.explorer.service;

import com.sea.explorer.exception.InvalidCommandException;
import com.sea.explorer.dto.InitRequest;
import com.sea.explorer.dto.ProbeStatus;
import com.sea.explorer.model.Grid;
import com.sea.explorer.model.Point;
import com.sea.explorer.model.Probe;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@Service
public class ProbeService {

    private Grid grid;
    private Probe probe;

    public ProbeStatus initialize(InitRequest req){
        Set<Point> obstacles=req.getObstacles() !=null ? Set.copyOf(req.getObstacles()) : Collections.emptySet();
        grid=new Grid(req.getGridWidth(),req.getGridHeight(), obstacles);
        probe=new Probe(req.getStart(),req.getDirection());
        return getStatus();
    }

    public ProbeStatus executeCommands(String commands){


        for (char c:commands.toCharArray()) {
            switch(c){

                case 'F' -> probe.moveForward(grid);
                case 'B' -> probe.moveBackward(grid);
                case 'L' -> probe.turnLeft();
                case 'R' -> probe.turnRight();
                default -> throw new InvalidCommandException("Unlnown command" +c);

            }
        }

        return getStatus();
    }

    public ProbeStatus  getStatus(){

        return new ProbeStatus(probe.getPos(),probe.getFacing(),probe.getVisited());
    }

    public List<Point> getVisited(){

        return probe.getVisited();
    }
}
