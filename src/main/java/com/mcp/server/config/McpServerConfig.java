package com.mcp.server.config;

import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.modelcontextprotocol.server.McpServer;
import io.modelcontextprotocol.spec.McpServerTransport;

@Configuration
public class McpServerConfig {
//	@Bean
//    public McpServer myMcpServer() {
//        return McpServer.builder()
//                .name("demo-mcp-server")
//                .version("1.0.0")
//                .addTool("greet", (input) -> {
//                    String name = input.getString("name");
//                    return Map.of("message", "Hello " + name + " from MCP Server!");
//                })
//                .build();
//    }
//
//    @Bean
//    public McpServerTransport mcpServerTransport(McpServer mcpServer) {
//        return new WebFluxMcpServerTransport(mcpServer);
//    }
}