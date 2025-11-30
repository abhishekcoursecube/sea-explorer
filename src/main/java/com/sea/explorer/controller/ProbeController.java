package com.sea.explorer.controller;


import com.sea.explorer.dto.CommandRequest;
import com.sea.explorer.dto.InitRequest;
import com.sea.explorer.dto.ProbeStatus;
import com.sea.explorer.model.Point;
import com.sea.explorer.service.ProbeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/probe")
public class ProbeController {

    private final ProbeService probeService;

   public ProbeController(ProbeService probeService){

       this.probeService=probeService;
   }

   @PostMapping("/init")
   public ProbeStatus init(@RequestBody InitRequest initRequest){

       return probeService.initialize(initRequest);
   }

    @PostMapping("/commands")
    public ProbeStatus execute(@RequestBody CommandRequest commandRequest){

        return probeService.executeCommands(commandRequest.getCommands());
    }

    @GetMapping("/status")
    public ProbeStatus status(){

        return probeService.getStatus();
    }

    @GetMapping("/visited")
    public List<Point> visited(){

        return probeService.getVisited();
    }


}
