
<h1 align="left">#Nebula Webhook (unofficial)</h1>

###

✅ Features
- Detects matching messages from `logs/latest.log` in real-time
- Sends Discord webhook notifications instantly
- Supports commands:
  - `/mbeldoz test` → sends a test webhook
  - `/mbeldoz reload` → reloads config without restarting Minecraft
- Optional blacklist filter (ignore certain words)
###
⚙️ How it works
Minecraft writes chat output into `logs/latest.log`.  
This mod runs a small background thread that “tails” the log file (reads new lines as they appear).

If a new log line contains your trigger text (example: `Failsafe triggered` or `NebulaClient`), it sends that line to your Discord webhook.
###
📦 Installation
1. Build the mod or download the jar from GitHub Actions artifacts
2. Put the `.jar` into your mods folder
###
🔧 Config
After running Minecraft once, the config file is created here:
.minecraft/config/nebulawebhook.cfg

Example settings:
- `webhookUrl` = your Discord webhook URL  
- `blacklist` = words separated by `|`
  - example: `Player Looking|Tp (low)`
###
✅ GitHub Auto Builds
This repo supports automatic builds using **GitHub Actions**.
