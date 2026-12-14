package com.example.cfgdetector.utils;

public class Edge {
    private int fromId;
    private int toId;
    private int opCodeIndex;

    public Edge(int fromId, int toId, int opCodeIndex) {
        this.fromId = fromId;
        this.toId = toId;
        this.opCodeIndex = opCodeIndex;
    }

    public int getFromId() {
        return fromId;
    }

    public int getToId() {
        return toId;
    }

    public int getOpCodeIndex() {
        return opCodeIndex;
    }
}