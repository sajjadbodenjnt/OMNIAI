# OmniPilot AI

A native Android Bengali comedy content studio, developed on the `omnipilot-browser-agent-mvp` branch.

## Current features
- Bengali comedy draft builder with topic, characters, and location inputs.
- 45–60 second skit outline with dialogue framework, punchline, shot list, caption, and hashtags.
- Copy to clipboard, Android share sheet, and save/restore the latest local draft.
- Quick links to official ChatGPT, Facebook, and Meta Business Suite websites.
- Dark Android UI; no Facebook credentials or tokens are collected.

## Agent foundation added
- Java tool registry and bounded execution entry point with an explicit human approval interface.
- Architecture and security checklists for model, browser, and Meta adapters.
- Unknown tools are rejected; approval is required for tools marked consequential.

These are integration foundations only. No GPT provider, browser runtime, Meta OAuth, or automatic Page publishing is connected yet.

## Honest capability notes
The current content builder uses local templates. It is **not ChatGPT**, does not access ChatGPT's internal systems, and does not publish to Facebook automatically. Opening the official website is only a shortcut. No unlimited or free ChatGPT API access is claimed.

Facebook Page publishing should be added using Meta's official OAuth and Graph API, with the necessary app permissions and user approval. Never enter passwords, OTPs, or cookies into this app.

## Build
The project uses Android Gradle Plugin 8.7.3, Gradle 8.9, Java 17, compile SDK 35, and minimum Android API 24.

From the repository root:
```bash
gradle --no-daemon assembleDebug
```

APK output:
```
app/build/outputs/apk/debug/app-debug.apk
```

A GitHub Actions workflow is configured to build a debug APK on pushes to the MVP branch and upload it as an artifact when the build succeeds.
