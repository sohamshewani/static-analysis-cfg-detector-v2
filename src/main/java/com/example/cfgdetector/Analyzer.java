package com.example.cfgdetector;

import java.util.List;

public class Analyzer {
    public List<String> analyze(List<Node> cfg) {
        List<String> findings = new ArrayList<>();
        for (Node node : cfg) {
            if (node.isDeadCode()) {
                findings.add("Potential dead code at node ID: " + node.getId());
            }
            if (node.isMemoryLeak()) {
                findings.add("Potential memory leak at node ID: " + node.getId());
            }
        }
        return findings;
    }
}