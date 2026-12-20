package com.sajjad.omnipilot.agent;

/** A capability exposed to the agent. Implementations must validate inputs and enforce domain policy. */
public interface AgentTool {
    String name();
    String description();
    boolean requiresUserApproval();
    ToolResult execute(String argumentsJson) throws Exception;
}
