package com.example.cfgdetector;

import java.io.File;
import java.util.List;

public class CfgDetector {
    public static void main(String[] args) {
        try {
            CfgDetector detector = new CfgDetector();
            detector.detect(new File("src/test/resources/test-bytecode.jar"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void detect(File bytecodeFile) {
        CfgBuilder builder = new CfgBuilder();
        List<Node> cfg = builder.build(bytecodeFile);
        Analyzer analyzer = new Analyzer();
        List<String> findings = analyzer.analyze(cfg);
        ReportGenerator reportGenerator = new ReportGenerator();
        reportGenerator.generateReport(findings);
    }
}