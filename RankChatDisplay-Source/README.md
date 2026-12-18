# RankChatDisplay (separate add-on)

This is a Paper plugin source project for Minecraft/Paper 1.21.11. It reads the existing
scoreboard teams created by the uploaded Rank System datapack. It does not create teams,
assign ranks, change permissions, or replace the datapack.

Chat format: `Owner: Alex: hello`

## Build
Requires Java 21 and Gradle 8+:
1. Run `gradle build` in this folder.
2. The plugin JAR will be in `build/libs/RankChatDisplay-1.0.0.jar`.

## Install on Aternos
1. Keep the original Rank System datapack installed.
2. Install the built JAR through Aternos > Software/Plugins (Paper).
3. Restart the server.

The plugin uses these exact team names from the uploaded datapack:
0Owner, 1Admin, 2Dev, 2Developer, 3Mod, 3Moderator, 4Supporter,
5Creator, 6YouTube, 7Twitch, 8MVP+, 9MVP, aVIP, bMember.

If another chat plugin overrides Paper chat rendering, its format may take precedence.
