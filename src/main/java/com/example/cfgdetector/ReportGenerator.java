package com.example.cfgdetector;

public class ReportGenerator {
    public void generateReport(List<String> findings) {
        for (String finding : findings) {
            System.out.println(finding);
        }
    }
}