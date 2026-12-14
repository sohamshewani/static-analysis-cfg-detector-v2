package com.example.cfgdetector.utils;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class BytecodeReader {
    public static InputStream readBytecode(File bytecodeFile) throws Exception {
        return new ByteArrayInputStream(readBytecode(bytecodeFile.getAbsolutePath()));
    }

    public static byte[] readBytecode(String bytecodePath) throws Exception {
        // Simplified example, replace with actual bytecode reading logic
        return new byte[]{};
    }

    public static int decodeOpCode(byte[] opCodeBytes) {
        return (opCodeBytes[0] & 0xff) << 8 | (opCodeBytes[1] & 0xff);
    }

    public static boolean isControlFlowOpCode(int opCode) {
        // Simplified example, replace with actual logic
        return opCode >= 0x00 && opCode <= 0x1F;
    }
}