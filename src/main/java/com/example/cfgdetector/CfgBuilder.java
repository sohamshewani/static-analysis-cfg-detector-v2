package com.example.cfgdetector;

import java.io.InputStream;
import java.util.List;
import java.util.Stack;

public class CfgBuilder {
    public List<Node> build(File bytecodeFile) throws Exception {
        InputStream inputStream = BytecodeReader.readBytecode(bytecodeFile);
        Stack<Node> nodeStack = new Stack<>();
        List<Node> cfg = new ArrayList<>();
        Node currentNode = null;
        byte[] currentOpCode = new byte[2];
        boolean isControlFlow = false;
        int opCodeIndex = 0;

        while (inputStream.read(currentOpCode) != -1) {
            int opCode = BytecodeReader.decodeOpCode(currentOpCode);
            if (BytecodeReader.isControlFlowOpCode(opCode)) {
                isControlFlow = true;
            }
            if (isControlFlow) {
                currentNode = new Node(opCodeIndex, opCode);
                nodeStack.push(currentNode);
                cfg.add(currentNode);
                isControlFlow = false;
            } else {
                if (!nodeStack.isEmpty()) {
                    Node parent = nodeStack.peek();
                    Edge edge = new Edge(parent.getId(), currentNode.getId(), opCodeIndex);
                    parent.addEdge(edge);
                    currentNode.addEdge(edge);
                }
            }
            opCodeIndex++;
        }
        return cfg;
    }
}