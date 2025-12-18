package com.mcp.server.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	
    @GetMapping("/ping")
    public String ping() {
        return "MCP Server Running";
    }
}
