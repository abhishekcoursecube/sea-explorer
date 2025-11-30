package com.sea.explorer.service;


import com.sea.explorer.exception.InvalidCommandException;
import com.sea.explorer.dto.InitRequest;
import com.sea.explorer.dto.ProbeStatus;
import com.sea.explorer.model.Direction;
import com.sea.explorer.model.Point;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProbeServiceTest {

    private ProbeService service;

    @BeforeEach
    void setup() {
        service = new ProbeService();
    }

    @Test
    void testInitializeProbe() {
        InitRequest req = new InitRequest();
        req.setGridWidth(5);
        req.setGridHeight(5);
        req.setStart(new Point(0, 0));
        req.setDirection(Direction.NORTH);

        ProbeStatus status = service.initialize(req);

        assertEquals(new Point(0,0), status.getPosition());
        assertEquals(Direction.NORTH, status.getDirection());
        assertEquals(List.of(new Point(0,0)), status.getVisited());
    }

    @Test
    void testMoveForward() {
        InitRequest req = new InitRequest();
        req.setGridWidth(5);
        req.setGridHeight(5);
        req.setStart(new Point(1, 1));
        req.setDirection(Direction.NORTH);
        service.initialize(req);
        service.executeCommands("FFRFF");

        ProbeStatus status = service.getStatus();
        assertEquals(new Point(3,3), status.getPosition());
        assertEquals(Direction.EAST, status.getDirection());
    }

    @Test
    void testTurnLeftRight() {
        InitRequest req = new InitRequest();
        req.setGridWidth(3);
        req.setGridHeight(3);
        req.setStart(new Point(1,1));
        req.setDirection(Direction.NORTH);

        service.initialize(req);
        service.executeCommands("L");
        assertEquals(Direction.WEST, service.getStatus().getDirection());
                service.executeCommands("R");
        assertEquals(Direction.NORTH, service.getStatus().getDirection());
    }

    @Test
    void testObstacleAvoidance() {
        InitRequest req = new InitRequest();
         req.setGridWidth(3);
         req.setGridHeight(3);
         req.setStart(new Point(0,0));
        req.setDirection(Direction.NORTH);
         req.setObstacles(List.of(new Point(0,1)));

        service.initialize(req);
        service.executeCommands("F");
        assertEquals(new Point(0,0), service.getStatus().getPosition());
    }

    @Test
    void testInvalidCommandThrows() {
        InitRequest req = new InitRequest();
        req.setGridWidth(3);
        req.setGridHeight(3);
        req.setStart(new Point(0,0));
        req.setDirection(Direction.NORTH);

        service.initialize(req);
        assertThrows(InvalidCommandException.class,() -> service.executeCommands("X"));
    }
}
