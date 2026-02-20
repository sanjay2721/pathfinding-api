package com.sanjay.pathfinder.model;

import java.util.List;

public class GraphResponse {

    private int distance;
    private List<Integer> path;
    private String message;

    public GraphResponse(int distance, List<Integer> path, String message) {
        this.distance = distance;
        this.path = path;
        this.message = message;
    }

    public int getDistance() {
        return distance;
    }

    public List<Integer> getPath() {
        return path;
    }

    public String getMessage() {
        return message;
    }
}