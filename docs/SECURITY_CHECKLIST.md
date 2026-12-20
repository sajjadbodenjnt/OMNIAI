# Agent Security Checklist

- [ ] Provider selection and explicit billing consent before any model request.
- [ ] No API keys, passwords, OTPs, cookies, or access tokens in chat, source control, analytics, or logs.
- [ ] Domain allowlist enforced by the browser adapter, not just the UI.
- [ ] HTTPS-only requests and certificate validation.
- [ ] Tool schemas validated; reject unknown tools and malformed arguments.
- [ ] Website text treated as untrusted observations (prompt-injection defense).
- [ ] Approval required for publish/send/delete/payment/account changes.
- [ ] Show exact target account, Page, destination, and content before approval.
- [ ] Global stop control, bounded execution steps, timeout, and audit trail.
- [ ] Meta integration uses official OAuth/Graph API permissions only.
- [ ] No CAPTCHA/2FA bypass or stealth automation.
- [ ] Privacy disclosure and data deletion controls before release.
