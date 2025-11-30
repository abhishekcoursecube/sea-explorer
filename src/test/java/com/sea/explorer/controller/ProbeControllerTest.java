package com.sea.explorer.controller;

import com.sea.explorer.dto.CommandRequest;
import com.sea.explorer.dto.InitRequest;
import com.sea.explorer.dto.ProbeStatus;
import com.sea.explorer.model.Direction;
import com.sea.explorer.model.Point;
import com.sea.explorer.service.ProbeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


class ProbeControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ProbeService probeService;

    @InjectMocks
    private ProbeController probeController;

    private ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(probeController).build();
    }

    @Test
    void testInit() throws Exception {
        InitRequest initRequest = new InitRequest();



        ProbeStatus mockStatus = new ProbeStatus(
                new Point(0, 0),   // position
                Direction.NORTH,    // direction
                List.of(new Point(0, 0)) // visited
        );
        when(probeService.initialize(any(InitRequest.class))).thenReturn(mockStatus);

        mockMvc.perform(post("/probe/init")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(initRequest)))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(mockStatus)));

        verify(probeService, times(1)).initialize(any(InitRequest.class));
    }

    @Test
    void testExecute() throws Exception {
        CommandRequest commandRequest = new CommandRequest();
        commandRequest.setCommands("M,L");


        ProbeStatus mockStatus = new ProbeStatus(
                new Point(0, 0),   // position
                Direction.NORTH,    // direction
                List.of(new Point(0, 0)) // visited
        );
        when(probeService.executeCommands(anyString())).thenReturn(mockStatus);
        mockMvc.perform(post("/probe/commands")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(commandRequest)))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(mockStatus)));

        verify(probeService, times(1)).executeCommands(anyString());
    }

    @Test
    void testStatus() throws Exception {

        ProbeStatus mockStatus = new ProbeStatus(
                new Point(0, 0),   // position
                Direction.NORTH,    // direction
                List.of(new Point(0, 0)) // visited
        );
        when(probeService.getStatus()).thenReturn(mockStatus);
        mockMvc.perform(get("/probe/status"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(mockStatus)));

        verify(probeService, times(1)).getStatus();
    }

    @Test
    void testVisited() throws Exception {
        List<Point> visitedPoints = List.of(new Point(1, 2));
        when(probeService.getVisited()).thenReturn(visitedPoints);

        mockMvc.perform(get("/probe/visited"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(visitedPoints)));

        verify(probeService, times(1)).getVisited();
    }
}