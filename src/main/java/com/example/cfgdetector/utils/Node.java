package com.example.cfgdetector.utils;

import java.util.ArrayList;
import java.util.List;

public class Node {
    private int id;
    private int opCode;
    private List<Edge> edges;

    public Node(int id, int opCode) {
        this.id = id;
        this.opCode = opCode;
        this.edges = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public int getOpCode() {
        return opCode;
    }

    public void addEdge(Edge edge) {
        edges.add(edge);
    }

    public boolean isDeadCode() {
        // Simplified example, replace with actual logic
        return opCode == 0x00;
    }

    public boolean isMemoryLeak() {
        // Simplified example, replace with actual logic
        return opCode == 0x01;
    }
}