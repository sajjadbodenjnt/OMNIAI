# OmniPilot AI — implementation roadmap

## Product goal
An Android workspace for creating original Bengali rural-comedy content, reviewing drafts, and eventually managing the owner's Facebook Page through official, authorized integrations.

## Current build — v0.2.0 content studio
- Native Android content studio for Bengali comedy.
- Inputs for video idea, characters, and location.
- Generates a 45–60 second scene outline, dialogue framework, punchline, shot list, caption, and hashtags using on-device templates.
- Copy, Android share-sheet, and local draft save/restore.
- Opens official ChatGPT, Facebook, and Meta Business Suite websites.
- No account credentials or tokens are collected.
- This local template engine is not ChatGPT and does not call a remote AI model.

## Safety and product constraints
- Never collect or store Facebook passwords, OTPs, or browser cookies.
- Use Meta OAuth and official Graph API for Page actions wherever available.
- Browser automation must be opt-in, visibly controllable, and limited to authorized domains.
- ChatGPT web login does not grant programmatic access to ChatGPT internals.
- A ChatGPT subscription is not an OpenAI API credential; no free unlimited GPT integration is promised.
- Require explicit confirmation before publishing, deleting, messaging, or other consequential actions.
- No spam, fake engagement, credential extraction, or bypassing CAPTCHAs/access controls.

## Next milestones
1. Improve content generation with selectable formats, tone, duration, recurring characters, and stronger dialogue variety.
2. Add a multi-draft library, edit-in-place, and approval queue.
3. Add Meta developer app setup guide and official OAuth / Page permissions after the owner configures their Meta app.
4. Add a browser-agent module only through a supported, user-visible automation runtime.
5. Add action history, audit log, disconnect controls, and permission status.
6. Build and test debug/release APKs on Android/Termux and verify installation on a real device.

## Free-tier reality
The content studio currently works offline without an API key. It does not contain ChatGPT or provide unlimited GPT access. Local open-source models may be integrated later, but require device storage, RAM, battery, and compute.
