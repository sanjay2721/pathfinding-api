package com.sanjay.pathfinder.service;

import com.sanjay.pathfinder.model.GraphRequest;
import com.sanjay.pathfinder.model.GraphResponse;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PathfindingService {

    public GraphResponse findShortestPath(GraphRequest request) {
        if (request.getNodes() <= 0) {
            return new GraphResponse(-1, new ArrayList<>(), "Invalid number of nodes");
        }

        if (request.getSource() < 0 || request.getDestination() < 0) {
            return new GraphResponse(-1, new ArrayList<>(), "Invalid source or destination");
        }

        int n = request.getNodes();
        List<List<Integer>> edges = request.getEdges();
        int source = request.getSource();
        int destination = request.getDestination();

        // Build adjacency list
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (List<Integer> edge : edges) {
            int u = edge.get(0);
            int v = edge.get(1);
            int w = edge.get(2);
            graph.get(u).add(new int[] { v, w });
        }

        // Dijkstra
        int[] dist = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        dist[source] = 0;
        pq.offer(new int[] { source, 0 });

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int node = current[0];
            int distance = current[1];

            if (distance > dist[node])
                continue;

            for (int[] neighbor : graph.get(node)) {
                int nextNode = neighbor[0];
                int weight = neighbor[1];

                if (dist[node] + weight < dist[nextNode]) {
                    dist[nextNode] = dist[node] + weight;
                    parent[nextNode] = node;
                    pq.offer(new int[] { nextNode, dist[nextNode] });
                }
            }
        }

        // Build path
        List<Integer> path = new ArrayList<>();
        if (dist[destination] == Integer.MAX_VALUE) {
            return new GraphResponse(-1, path, "No path exists");
        }

        for (int at = destination; at != -1; at = parent[at]) {
            path.add(at);
        }
        Collections.reverse(path);

        return new GraphResponse(dist[destination], path, "Success");
    }
}