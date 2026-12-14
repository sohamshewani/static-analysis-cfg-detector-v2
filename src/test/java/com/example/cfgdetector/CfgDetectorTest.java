package com.example.cfgdetector;

import org.junit.jupiter.api.Test;

public class CfgDetectorTest {
    @Test
    public void testDetection() {
        // Arrange
        CfgDetector detector = new CfgDetector();
        File testBytecodeFile = new File("src/test/resources/test-bytecode.jar");

        // Act
        detector.detect(testBytecodeFile);

        // Assert
        // Test the findings for correctness
    }
}