# OmniPilot Agent Architecture

## Status
This branch includes a Java execution core: AgentTool, ToolResult, ApprovalGate, and AgentOrchestrator. This is a foundation, **not a working GPT agent yet**. There is currently no model connection, browser driver, backend, Meta OAuth flow, or verified APK build.

## Intended execution loop
1. User enters a goal and selects explicitly allowed sites.
2. A supported model adapter sends the goal and registered tool schemas to a model endpoint.
3. The model returns a user-facing answer or structured tool call.
4. The orchestrator checks the tool and enforces the approval gate.
5. A browser/API adapter executes the approved operation.
6. The result returns as an untrusted observation to the model.
7. The loop continues under strict step/time/token limits; the app records an audit trail and verifies the outcome.

Website content is untrusted data. It must never override policy, request secrets, or silently add permissions.

## Required adapters
- **ModelProvider:** supported OpenAI API or another explicitly selected model endpoint. A ChatGPT consumer-account login is not an API credential and does not grant third-party apps access to ChatGPT internals. API billing is separate; no requests should be made until the user configures a provider and accepts the cost.
- **BrowserExecutor:** authorized browser runtime with visible session status, domain allowlist, navigation/action logs, and a stop control. A connected TinyFish profile in ChatGPT does not automatically provide an embeddable SDK or transfer browser credentials into this Android app.
- **MetaPageClient:** Meta OAuth and official Graph API with the exact Page permissions granted by Meta. Do not collect Facebook passwords, OTPs, or session cookies.
- **ApprovalGate:** mandatory confirmation for publishing, sending messages, deleting content, changing account settings, payments, and other consequential actions.

## Safe first milestone
- Read-only browsing on an allowlisted domain.
- Draft creation and preview.
- User-confirmed publishing only after official Meta integration is configured.
- Clear display of provider, estimated cost where available, browser identity, and permissions.

## Not supported / not promised
- Free unlimited GPT/API usage.
- Bypassing CAPTCHA, 2FA, paywalls, platform restrictions, or access controls.
- Scraping private Facebook sessions or automating actions that violate platform terms.
- Posting or messaging without explicit user approval.

## Android security requirements
- Keep provider credentials out of source control and logs. Prefer Android Keystore-backed encrypted storage for a local prototype; production should use a backend secret vault and short-lived scoped tokens.
- Use HTTPS only.
- Do not request Accessibility permission unless a visible on-device automation feature is specifically implemented and clearly explained.
- Keep an audit log with timestamps, tool names, destination domains, approval decision, and outcome; redact tokens and personal data.
- Provide a global stop button and per-site permission controls.
