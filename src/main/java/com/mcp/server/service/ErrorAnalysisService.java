package com.mcp.server.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import com.mcp.server.dto.ErrorAnalysisResult;

@Service
public class ErrorAnalysisService {

    @Tool(description = "Analyze backend error and suggest explanation, root cause, and fix")
    public ErrorAnalysisResult analyzeError(String message) {

        // MCP tool ONLY defines structure
        // LLM fills this in from client side

        return new ErrorAnalysisResult(
                "Explain the error: " + message,
                "Identify the root cause of: " + message,
                "Suggest a fix for: " + message
        );
    }
}
