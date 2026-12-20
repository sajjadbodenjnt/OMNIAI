package com.sajjad.omnipilot.agent;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Safe execution core for a future GPT tool-calling adapter. No model or browser is bundled here. */
public final class AgentOrchestrator {
    private final Map<String, AgentTool> tools = new LinkedHashMap<>();
    private final ApprovalGate approvalGate;
    public AgentOrchestrator(ApprovalGate approvalGate) {
        if (approvalGate == null) throw new IllegalArgumentException("ApprovalGate is required");
        this.approvalGate = approvalGate;
    }
    public void registerTool(AgentTool tool) {
        if (tool == null || tool.name() == null || tool.name().trim().isEmpty()) throw new IllegalArgumentException("A named tool is required");
        if (tools.containsKey(tool.name())) throw new IllegalArgumentException("Duplicate tool: " + tool.name());
        tools.put(tool.name(), tool);
    }
    public Map<String, String> availableTools() {
        Map<String, String> result = new LinkedHashMap<>();
        for (AgentTool tool : tools.values()) result.put(tool.name(), tool.description());
        return Collections.unmodifiableMap(result);
    }
    public ToolResult executeProposedCall(String toolName, String argumentsJson, String approvalSummary) {
        AgentTool tool = tools.get(toolName);
        if (tool == null) return ToolResult.failure("Unknown tool: " + toolName);
        if (tool.requiresUserApproval() && !approvalGate.requestApproval(toolName, approvalSummary == null ? "" : approvalSummary)) return ToolResult.failure("User declined or did not approve this action.");
        try {
            ToolResult result = tool.execute(argumentsJson == null ? "{}" : argumentsJson);
            return result == null ? ToolResult.failure("Tool returned no result.") : result;
        } catch (Exception e) {
            return ToolResult.failure("Tool failed: " + e.getClass().getSimpleName());
        }
    }
}
