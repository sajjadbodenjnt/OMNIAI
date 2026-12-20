package com.sajjad.omnipilot.agent;

/** UI implementation must show the exact action and destination before returning true. */
public interface ApprovalGate {
    boolean requestApproval(String actionName, String humanReadableSummary);
}
