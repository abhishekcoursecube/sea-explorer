package com.sea.explorer.model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
@Getter
public class Probe {

    private Point pos;
    private Direction facing;
    private final List<Point> visited=new ArrayList<>();

    public Probe(Point start,Direction facing){

       this.pos=start;
       this.facing=facing;
       this.visited.add(start);
    }

    public void turnLeft(){

        facing=facing.turnLeft();
    }

    public void turnRight(){

        facing=facing.turnRight();
    }

    public void moveForward(Grid grid){

        move(1,grid);


    }

    public void moveBackward(Grid grid){


        move(-1,grid);

    }


    private void move(int delta,Grid grid){

        Point next=switch (facing){

            case NORTH -> new Point(pos.getX(), pos.getY()+delta);
            case SOUTH -> new Point(pos.getX(), pos.getY()-delta);
            case EAST -> new Point(pos.getX()+delta, pos.getY());
            case WEST -> new Point(pos.getX() - delta, pos.getY());
        };

        if(grid.IsInbound(next) && !grid.hasObstacles(next)){

            pos=next;
            visited.add(next);
        }
    }

    public List<Point> getVisited(){

        return Collections.unmodifiableList(visited);
    }
}
