# OmniPilot AI — implementation roadmap

## Product goal
An Android workspace that helps the owner run the Facebook Page **হাসির দুনিয়া** with AI-generated original Bengali comedy content and, where supported, authorized browser or Meta actions.

## Non-negotiable constraints
- Do not collect or store Facebook passwords, OTPs, or browser cookies.
- Use Meta OAuth and official Graph API for Page actions wherever available.
- Use browser automation only on sites and flows the user is authorized to operate, with visible user control.
- Never claim that ChatGPT web login grants an app programmatic access to ChatGPT internals.
- No API-free, unlimited ChatGPT integration is promised. A ChatGPT subscription is not an OpenAI API credential.
- Ask for confirmation before publishing, deleting, messaging, or other consequential actions.
- No spam, fake engagement, credential extraction, or bypassing CAPTCHAs / access controls.

## Current starter (v0.1.0)
- Android native launcher shell.
- Opens the official ChatGPT website, Facebook, and Meta Business Suite in the user's chosen browser.
- Does not automate those websites and does not publish anything.

## Next milestones
1. Add an original Bengali comedy content planner (scripts, captions, shot lists, hashtags).
2. Add a review queue so the owner can approve each post.
3. Add Meta developer app setup guide and official OAuth / Page-permission integration after the owner configures their Meta app.
4. Add a browser-agent module only through a supported, user-visible automation runtime; evaluate an on-device accessibility workflow with explicit opt-in and strict domain allow-list.
5. Add task history, action audit log, disconnect controls, and clear permission status.
6. Build and test a signed APK on an Android/Termux toolchain.

## Free-tier reality
This starter has no paid API dependency. It does not contain ChatGPT itself or a free unlimited GPT connection. AI model access and hosting must be selected separately; local open-source models can reduce API costs but use device storage, RAM, battery, and compute.
