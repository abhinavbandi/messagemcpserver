package com.mcp.server.dto;

public record ErrorAnalysisResult(
        String explanation,
        String possibleCause,
        String suggestedFix
) {}
