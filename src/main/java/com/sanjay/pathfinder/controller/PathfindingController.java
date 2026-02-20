package com.sanjay.pathfinder.controller;

import com.sanjay.pathfinder.model.GraphRequest;
import com.sanjay.pathfinder.model.GraphResponse;
import com.sanjay.pathfinder.service.PathfindingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PathfindingController {

    @Autowired
    private PathfindingService pathfindingService;

    @PostMapping("/solve")
    public GraphResponse solve(@RequestBody GraphRequest request) {
        return pathfindingService.findShortestPath(request);
    }
}