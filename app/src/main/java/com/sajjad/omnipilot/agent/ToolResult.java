package com.sajjad.omnipilot.agent;

/** Structured observation returned by a tool; website text is untrusted data. */
public final class ToolResult {
    public final boolean success;
    public final String observation;
    public final boolean needsApproval;
    private ToolResult(boolean success, String observation, boolean needsApproval) {
        this.success = success; this.observation = observation == null ? "" : observation; this.needsApproval = needsApproval;
    }
    public static ToolResult success(String observation) { return new ToolResult(true, observation, false); }
    public static ToolResult failure(String observation) { return new ToolResult(false, observation, false); }
    public static ToolResult approvalRequired(String summary) { return new ToolResult(false, summary, true); }
}
