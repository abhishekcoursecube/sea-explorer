package com.sea.explorer.model;

import lombok.Getter;

import java.util.HashSet;
import java.util.Set;

@Getter
public class Grid {
    private final int width;
    private final int height;

    private final Set<Point> obstacles=new HashSet<>();


    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public Grid(int width, int height,Set<Point> obstacles) {
        this.width = width;
        this.height = height;
        if(obstacles !=null) this.obstacles.addAll(obstacles);

    }
   public boolean IsInbound(Point point){

        return point.getX() >= 0 && point.getX() < width && point.getY() >=0 && point.getY() < height;

   }

   public boolean hasObstacles(Point point){
         return  obstacles.contains(point);
   }




}
