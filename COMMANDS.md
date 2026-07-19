<div align="center">

# Elysium Server Command Reference

<strong>Complete reference for commands declared in <code>GameCommands</code></strong>

<sub>Generated 2026-07-18 · 193 command definitions · 219 callable names including aliases</sub>

</div>

---

## Overview

This reference documents every active `new Command(...)` declaration found in the supplied `GameCommands` source. Commands are grouped by their minimum `PlayerPrivilege` and sorted alphabetically within each group.

> [!IMPORTANT]
> The source also registers commands from separate command modules. Those modules are listed > below, but their individual commands are not included because their source files were not > part of the supplied file.

<table>
<thead><tr><th>Access tier</th><th>Definitions</th></tr></thead>
<tbody>
<tr><td>🟢 <strong>Player</strong></td><td align="center">31</td></tr>
<tr><td>🔵 <strong>Support</strong></td><td align="center">10</td></tr>
<tr><td>🟣 <strong>Moderator</strong></td><td align="center">9</td></tr>
<tr><td>🟠 <strong>Senior Moderator</strong></td><td align="center">2</td></tr>
<tr><td>🧪 <strong>Forum Moderator</strong></td><td align="center">13</td></tr>
<tr><td>🔴 <strong>Administrator</strong></td><td align="center">55</td></tr>
<tr><td>⚙️ <strong>Developer</strong></td><td align="center">73</td></tr>
</tbody>
</table>

### Syntax

- `<value>` is required.
- `[value]` is optional.
- `<text...>` or `<player_name>` may contain multiple words unless the implementation only reads one argument.
- Commands are shown with the `::` prefix used by the server.
- **Interactive** commands open an input prompt, dialogue, or selection menu.
- **Console output** commands primarily write their result to the server console.
- **High impact** commands can materially alter players, world state, privileges, or server operation.

### Source documentation audit

- Commands with an explicit source description: **97**
- Commands without an explicit source description: **96**
- Missing descriptions in this document were inferred from each command handler.

### Registered external command modules

- `CustomCommands`
- `PlayerCommands`
- `CrystalCommands`
- `MiddleManCommands`
- `AdministratorCommands`
- `DeveloperCommands`
- `SanctionCommands`
- `BotPrevention`
- `ChambersCommands`
- `PerkCommands`
- `UniversalShopCommands`

---

## Command Reference

<details>
<summary><strong>🟢 Player Commands</strong> — 31 definitions</summary>

<br>

<table>
<thead>
<tr>
<th width="20%">Command</th>
<th width="24%">Usage</th>
<th>Description</th>
<th width="14%">Notes</th>
</tr>
</thead>
<tbody>
<tr>
<td><strong><code>::2fa</code></strong></td>
<td><code>::2fa</code></td>
<td>Opens the account page used to manage two-factor authentication.<br><sub>Source line 2580</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::advent</code></strong></td>
<td><code>::advent</code></td>
<td>Opens the Advent Calendar interface.<br><sub>Source line 2574</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::benefits</code></strong></td>
<td><code>::benefits</code></td>
<td>Opens the hosted membership-benefits reference sheet.<br><sub>Source line 1848</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::boosters</code></strong></td>
<td><code>::boosters</code></td>
<td>Opens your active boosters.<br><sub>Source line 170</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::ccban</code></strong></td>
<td><code>::ccban &lt;player_name&gt;</code></td>
<td>Ban given user from your clan chat.<br><sub>Source line 630</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::ccunban</code></strong></td>
<td><code>::ccunban &lt;player_name&gt;</code></td>
<td>Unban given user from your clan chat.<br><sub>Source line 633</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::checkowner</code></strong></td>
<td><code>::checkowner</code></td>
<td>Restores developer privileges when the executing account is configured as an owner.<br><sub>Source line 2542</sub></td>
<td>🔐 Owner-only check</td>
</tr>
<tr>
<td><strong><code>::commands</code></strong></td>
<td><code>::commands</code></td>
<td>Opens an in-game journal containing commands the player is eligible to use and that have descriptions.<br><sub>Source line 1709</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::coords</code></strong><br><sub>Aliases: <code>::mypos</code> · <code>::coord</code></sub></td>
<td><code>::coords</code></td>
<td>Informs the player about their coordinates. (Used for debugging).<br><sub>Source line 2465</sub></td>
<td>🖥️ Console output</td>
</tr>
<tr>
<td><strong><code>::discord</code></strong></td>
<td><code>::discord</code></td>
<td>Opens the configured Discord invitation.<br><sub>Source line 2577</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::droprate</code></strong><br><sub>Aliases: <code>::dr</code></sub></td>
<td><code>::droprate</code></td>
<td>Displays your drop rate.<br><sub>Source line 2441</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::duel</code></strong></td>
<td><code>::duel</code></td>
<td>Teleport to duel arena.<br><sub>Source line 932</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::edge</code></strong></td>
<td><code>::edge</code></td>
<td>Teleport to edgeville.<br><sub>Source line 1074</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::event</code></strong></td>
<td><code>::event</code></td>
<td>Teleport to event boss.<br><sub>Source line 1141</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::gambling</code></strong><br><sub>Aliases: <code>::gamble</code> · <code>::dice</code> · <code>::dicing</code> · <code>::fp</code> · <code>::flowerpoker</code> · <code>::flower</code></sub></td>
<td><code>::gambling</code></td>
<td>Teleports you to the gambling zone.<br><sub>Source line 460</sub></td>
<td>💬 Interactive</td>
</tr>
<tr>
<td><strong><code>::home</code></strong></td>
<td><code>::home</code></td>
<td>Teleport home.<br><sub>Source line 1088</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::hs</code></strong><br><sub>Aliases: <code>::highscores</code> · <code>::highscore</code> · <code>::hiscores</code> · <code>::hiscore</code></sub></td>
<td><code>::hs</code></td>
<td>Opens the highscores interface.<br><sub>Source line 2571</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::ping</code></strong></td>
<td><code>::ping</code></td>
<td>Sends a pulse to the client, after which the client will respond to the server with your current FPS, GC count &amp; the time it took to respond.<br><sub>Source line 1731</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::rules</code></strong></td>
<td><code>::rules</code></td>
<td>Opens the configured server-rules webpage.<br><sub>Source line 2568</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::shops</code></strong></td>
<td><code>::shops</code></td>
<td>Opens the universal shop interface.<br><sub>Source line 1081</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::skull</code></strong></td>
<td><code>::skull</code></td>
<td>Skulls your character without another player.<br><sub>Source line 490</sub></td>
<td>💬 Interactive</td>
</tr>
<tr>
<td><strong><code>::staff</code></strong><br><sub>Aliases: <code>::staffonline</code> · <code>::onlinestaff</code></sub></td>
<td><code>::staff</code></td>
<td>List staff members currently online.<br><sub>Source line 2559</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::store</code></strong><br><sub>Aliases: <code>::donate</code></sub></td>
<td><code>::store</code></td>
<td>Opens the credit-store interface.<br><sub>Source line 2565</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::thread</code></strong></td>
<td><code>::thread &lt;thread_id&gt;</code></td>
<td>Opens a forum thread by numeric thread ID.<br><sub>Source line 2551</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::toggles</code></strong></td>
<td><code>::toggles</code></td>
<td>Opens your premium toggles.<br><sub>Source line 201</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::train</code></strong></td>
<td><code>::train</code></td>
<td>Teleport to rock crabs.<br><sub>Source line 1026</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::vote</code></strong><br><sub>Aliases: <code>::voting</code></sub></td>
<td><code>::vote</code></td>
<td>Opens the voting interface.<br><sub>Source line 2562</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::wiki</code></strong></td>
<td><code>::wiki &lt;page_name...&gt;</code></td>
<td>Opens the requested Old School RuneScape Wiki page.<br><sub>Source line 1843</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::xplock</code></strong></td>
<td><code>::xplock</code></td>
<td>Toggles combat experience gain on or off.<br><sub>Source line 454</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::yell</code></strong></td>
<td><code>::yell &lt;message...&gt;</code></td>
<td>Sends a global message, subject to mute, membership, and cooldown restrictions.<br><sub>Source line 2586</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::youtube</code></strong></td>
<td><code>::youtube</code></td>
<td>Opens the configured YouTube page.<br><sub>Source line 2583</sub></td>
<td>—</td>
</tr>
</tbody>
</table>

</details>

<details>
<summary><strong>🔵 Support Commands</strong> — 10 definitions</summary>

<br>

<table>
<thead>
<tr>
<th width="20%">Command</th>
<th width="24%">Usage</th>
<th>Description</th>
<th width="14%">Notes</th>
</tr>
</thead>
<tbody>
<tr>
<td><strong><code>::checkbank</code></strong></td>
<td><code>::checkbank &lt;player_name&gt;</code></td>
<td>Check bank of given player.<br><sub>Source line 657</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::checkgear</code></strong></td>
<td><code>::checkgear &lt;player_name&gt;</code></td>
<td>Check current worn equipment of a player.<br><sub>Source line 678</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::checkinv</code></strong></td>
<td><code>::checkinv &lt;player_name&gt;</code></td>
<td>Check inv of given player.<br><sub>Source line 640</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::clearfriendlist</code></strong></td>
<td><code>::clearfriendlist</code></td>
<td>Remove all entries from friend list.<br><sub>Source line 626</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::deepcoords</code></strong></td>
<td><code>::deepcoords</code></td>
<td>Displays detailed coordinate, chunk, region, hash, and area information.<br><sub>Source line 2470</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::players</code></strong></td>
<td><code>::players</code></td>
<td>Opens a journal of online players, their areas, and—where permitted—their coordinates.<br><sub>Source line 2335</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::rp</code></strong></td>
<td><code>::rp</code></td>
<td>Adds one rotten potato to the player’s inventory if one is not already carried.<br><sub>Source line 2363</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::si</code></strong></td>
<td><code>::si</code></td>
<td>Teleport to the staff area.<br><sub>Source line 979</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::teletome</code></strong></td>
<td><code>::teletome &lt;player_name&gt;</code></td>
<td>Force-teleports the selected online player to the executing staff member.<br><sub>Source line 2395</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::timeout</code></strong></td>
<td><code>::timeout</code></td>
<td>Toggles staff logout-timer for current session.<br><sub>Source line 439</sub></td>
<td>—</td>
</tr>
</tbody>
</table>

</details>

<details>
<summary><strong>🟣 Moderator Commands</strong> — 9 definitions</summary>

<br>

<table>
<thead>
<tr>
<th width="20%">Command</th>
<th width="24%">Usage</th>
<th>Description</th>
<th width="14%">Notes</th>
</tr>
</thead>
<tbody>
<tr>
<td><strong><code>::bosstimers</code></strong></td>
<td><code>::bosstimers</code></td>
<td>Opens boss spawn timer menu.<br><sub>Source line 446</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::checkrandom</code></strong></td>
<td><code>::checkrandom</code></td>
<td>Starts or resumes the Evil Bob random event for the executing moderator when permitted.<br><sub>Source line 584</sub></td>
<td>🔐 Owner-only check<br>🧭 World-profile restricted</td>
</tr>
<tr>
<td><strong><code>::heatmaps</code></strong></td>
<td><code>::heatmaps &lt;0|1&gt;</code></td>
<td>Toggles heatmap mode.<br><sub>Source line 870</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::ip</code></strong></td>
<td><code>::ip</code></td>
<td>Prompts for an online player and displays their IP address when allowed.<br><sub>Source line 731</sub></td>
<td>💬 Interactive<br>🧭 World-profile restricted</td>
</tr>
<tr>
<td><strong><code>::mobileplayers</code></strong></td>
<td><code>::mobileplayers</code></td>
<td>Opens a journal listing online mobile players and their coordinates.<br><sub>Source line 2373</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::movehome</code></strong></td>
<td><code>::movehome &lt;player_name&gt;</code></td>
<td>Immediately teleports the selected online player to the home location.<br><sub>Source line 616</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::pc</code></strong></td>
<td><code>::pc</code></td>
<td>Opens the pest control modification menu.<br><sub>Source line 801</sub></td>
<td>💬 Interactive</td>
</tr>
<tr>
<td><strong><code>::random</code></strong></td>
<td><code>::random &lt;player_name&gt;</code></td>
<td>Initiate a random event for a user.<br><sub>Source line 601</sub></td>
<td>🔐 Owner-only check<br>🧭 World-profile restricted</td>
</tr>
<tr>
<td><strong><code>::related</code></strong></td>
<td><code>::related &lt;player_name&gt;</code></td>
<td>Directs staff to the Discord command used for related-account searches.<br><sub>Source line 556</sub></td>
<td>—</td>
</tr>
</tbody>
</table>

</details>

<details>
<summary><strong>🟠 Senior Moderator Commands</strong> — 2 definitions</summary>

<br>

<table>
<thead>
<tr>
<th width="20%">Command</th>
<th width="24%">Usage</th>
<th>Description</th>
<th width="14%">Notes</th>
</tr>
</thead>
<tbody>
<tr>
<td><strong><code>::addbroadcast</code></strong></td>
<td><code>::addbroadcast &lt;item_id&gt;</code></td>
<td>Adds an item to the dynamic rare-drop broadcast list after confirmation.<br><sub>Source line 288</sub></td>
<td>💬 Interactive</td>
</tr>
<tr>
<td><strong><code>::removebroadcast</code></strong></td>
<td><code>::removebroadcast</code></td>
<td>Opens a menu to remove one or all dynamic rare-drop broadcasts.<br><sub>Source line 302</sub></td>
<td>💬 Interactive</td>
</tr>
</tbody>
</table>

</details>

<details>
<summary><strong>🧪 Forum Moderator Commands</strong> — 13 definitions</summary>

<br>

<table>
<thead>
<tr>
<th width="20%">Command</th>
<th width="24%">Usage</th>
<th>Description</th>
<th width="14%">Notes</th>
</tr>
</thead>
<tbody>
<tr>
<td><strong><code>::copy</code></strong></td>
<td><code>::copy &lt;player_name&gt;</code></td>
<td>Copies another player’s inventory and equipment onto the executing player.<br><sub>Source line 1874</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::god</code></strong></td>
<td><code>::god</code></td>
<td>Sets all your bonuses to 15000.<br><sub>Source line 1937</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::heal</code></strong><br><sub>Aliases: <code>::hitpoints</code> · <code>::hp</code></sub></td>
<td><code>::heal [amount]</code></td>
<td>Sets your health to your max or requested value.<br><sub>Source line 2017</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::hide</code></strong></td>
<td><code>::hide</code></td>
<td>Hides or unhides your character.<br><sub>Source line 1735</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::item</code></strong></td>
<td><code>::item &lt;item_id&gt; [amount] [charges]</code></td>
<td>Spawns an item in your inventory. If undefined, amount is set to 1 and charges are set to the default of said item.<br><sub>Source line 2121</sub></td>
<td>🧭 World-profile restricted<br>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::itemn</code></strong></td>
<td><code>::itemn &lt;name...&gt;</code></td>
<td>Displays a list of items that meet the requested name criteria.<br><sub>Source line 2236</sub></td>
<td>💬 Interactive<br>🧭 World-profile restricted</td>
</tr>
<tr>
<td><strong><code>::kick</code></strong></td>
<td><code>::kick &lt;player_name&gt;</code></td>
<td>Disconnects a user.<br><sub>Source line 1635</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::master</code></strong></td>
<td><code>::master</code></td>
<td>Sets all your levels to 99.<br><sub>Source line 2135</sub></td>
<td>🧭 World-profile restricted<br>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::setlevel</code></strong></td>
<td><code>::setlevel [temp] &lt;skill|id&gt; &lt;level&gt;</code></td>
<td>Sets or temporarily boosts one of the executing player’s skills.<br><sub>Source line 1579</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::tele</code></strong></td>
<td><code>::tele &lt;x&gt; &lt;y&gt; [plane]</code></td>
<td>Teleports you to the requested coordinates.<br><sub>Source line 2171</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::teleto</code></strong></td>
<td><code>::teleto &lt;player_name&gt;</code></td>
<td>Teleports the executing staff member to the selected online player.<br><sub>Source line 2412</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::unlimitedrunes</code></strong><br><sub>Aliases: <code>::unlrunes</code> · <code>::runes</code></sub></td>
<td><code>::unlimitedrunes</code></td>
<td>Grants you unlimited runes.<br><sub>Source line 1246</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::unmaster</code></strong></td>
<td><code>::unmaster</code></td>
<td>Sets all your levels to 1.<br><sub>Source line 2149</sub></td>
<td>🧭 World-profile restricted<br>⚠️ High impact</td>
</tr>
</tbody>
</table>

</details>

<details>
<summary><strong>🔴 Administrator Commands</strong> — 55 definitions</summary>

<br>

<table>
<thead>
<tr>
<th width="20%">Command</th>
<th width="24%">Usage</th>
<th>Description</th>
<th width="14%">Notes</th>
</tr>
</thead>
<tbody>
<tr>
<td><strong><code>::addspins</code></strong></td>
<td><code>::addspins &lt;amount&gt;</code></td>
<td>Adds the specified number of Wheel of Fortune spins to the player.<br><sub>Source line 285</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::area</code></strong></td>
<td><code>::area</code></td>
<td>Displays the player’s current active area.<br><sub>Source line 1461</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::areas</code></strong></td>
<td><code>::areas &lt;player_name&gt;</code></td>
<td>Displays the area hierarchy for a selected online player.<br><sub>Source line 1478</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::attr</code></strong></td>
<td><code>::attr &lt;attribute_name...&gt;</code></td>
<td>Displays the value of a named persistent player attribute.<br><sub>Source line 1307</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::bonusxp</code></strong></td>
<td><code>::bonusxp</code></td>
<td>Prompts for a date and configures the global bonus-experience expiration time.<br><sub>Source line 398</sub></td>
<td>💬 Interactive<br>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::checkarea</code></strong></td>
<td><code>::checkarea</code></td>
<td>Displays the globally resolved area containing the player.<br><sub>Source line 1453</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::disablewintertodt</code></strong></td>
<td><code>::disablewintertodt</code></td>
<td>Toggles access to the Wintertodt&#x27;s prison.<br><sub>Source line 448</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::duration</code></strong></td>
<td><code>::duration &lt;animation_id&gt;</code></td>
<td>Displays the duration of the requested animation definition.<br><sub>Source line 1681</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::empty</code></strong></td>
<td><code>::empty</code></td>
<td>Clears the executing player’s inventory.<br><sub>Source line 2487</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::enter</code></strong></td>
<td><code>::enter</code></td>
<td>Enters the player’s POH using the current building-mode setting.<br><sub>Source line 1964</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::eventstage</code></strong></td>
<td><code>::eventstage</code></td>
<td>Prompts for a player and changes their A Christmas Warble event stage.<br><sub>Source line 373</sub></td>
<td>💬 Interactive</td>
</tr>
<tr>
<td><strong><code>::extract</code></strong></td>
<td><code>::extract</code></td>
<td>Runs the animation extraction utility.<br><sub>Source line 1701</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::findobj</code></strong></td>
<td><code>::findobj &lt;object_id&gt;</code></td>
<td>Scans loaded map regions for an object ID and prints matching region IDs to the server console.<br><sub>Source line 244</sub></td>
<td>🖥️ Console output</td>
</tr>
<tr>
<td><strong><code>::gc</code></strong></td>
<td><code>::gc</code></td>
<td>Requests Java garbage collection when running on a development world.<br><sub>Source line 432</sub></td>
<td>🧭 World-profile restricted</td>
</tr>
<tr>
<td><strong><code>::gfx</code></strong></td>
<td><code>::gfx &lt;graphics_id&gt;</code></td>
<td>Performs the requested graphics.<br><sub>Source line 1986</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::hphudclose</code></strong></td>
<td><code>::hphudclose</code></td>
<td>Closes the currently displayed boss health HUD.<br><sub>Source line 267</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::hphudopen</code></strong></td>
<td><code>::hphudopen</code></td>
<td>Opens a test boss health HUD using Nex with 1,500 hitpoints.<br><sub>Source line 240</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::intertext</code></strong></td>
<td><code>::intertext &lt;component_id&gt; &lt;text...&gt;</code></td>
<td>Sets text on a component of interface 482.<br><sub>Source line 2214</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::leave</code></strong></td>
<td><code>::leave</code></td>
<td>Leaves the player’s POH.<br><sub>Source line 1967</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::lt-1</code></strong></td>
<td><code>::lt-1</code></td>
<td>Clears the player’s loot-key settings.<br><sub>Source line 271</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::lt-n</code></strong></td>
<td><code>::lt-n</code></td>
<td>Creates a loot key containing a snapshot of the player’s current inventory.<br><sub>Source line 274</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::nametag</code></strong></td>
<td><code>::nametag &lt;index&gt; &lt;text...&gt;</code></td>
<td>Sets a custom name-tag value at the requested index.<br><sub>Source line 1630</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::npc</code></strong></td>
<td><code>::npc &lt;npc_id&gt;</code></td>
<td>Spawns a temporary NPC on the player’s tile.<br><sub>Source line 2094</sub></td>
<td>🔐 Owner-only check</td>
</tr>
<tr>
<td><strong><code>::npcn</code></strong></td>
<td><code>::npcn &lt;name...&gt;</code></td>
<td>Displays a list of npcs that meet the requested name criteria.<br><sub>Source line 2319</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::npcperm</code></strong></td>
<td><code>::npcperm &lt;npc_id&gt;</code></td>
<td>Spawns a permanent NPC on the player’s tile.<br><sub>Source line 2101</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::objectn</code></strong></td>
<td><code>::objectn &lt;name...&gt;</code></td>
<td>Displays a list of objects that meet the requested name criteria.<br><sub>Source line 2299</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::objs</code></strong></td>
<td><code>::objs</code></td>
<td>Lists every object occupying the player’s current tile, including ID, type, rotation, and location.<br><sub>Source line 418</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::objtypes</code></strong></td>
<td><code>::objtypes &lt;object_id&gt;</code></td>
<td>Sends a game message about the valid types of the requested object.<br><sub>Source line 2221</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::objvar</code></strong></td>
<td><code>::objvar &lt;object_id&gt;</code></td>
<td>Finds an object’s controlling varbit or varp, reports it, and sets it to 1.<br><sub>Source line 1686</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::overlay</code></strong></td>
<td><code>::overlay &lt;interface_id&gt;</code></td>
<td>Sends an overlay of the requested id.<br><sub>Source line 2386</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::pnpc</code></strong></td>
<td><code>::pnpc &lt;npc_id&gt;</code></td>
<td>Changes the player’s appearance into the requested NPC.<br><sub>Source line 2104</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::pray</code></strong><br><sub>Aliases: <code>::prayer</code></sub></td>
<td><code>::pray [amount]</code></td>
<td>Sets your prayer to your max or requested value.<br><sub>Source line 2034</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::printenum</code></strong></td>
<td><code>::printenum &lt;enum_id&gt; [item]</code></td>
<td>Prints the requested enum definition to the server console, optionally resolving values as item names.<br><sub>Source line 1859</sub></td>
<td>🖥️ Console output</td>
</tr>
<tr>
<td><strong><code>::printmasks</code></strong></td>
<td><code>::printmasks &lt;mask_value&gt;</code></td>
<td>Prints the decoded access-mask builder for a numeric mask value to the server console.<br><sub>Source line 1677</sub></td>
<td>🖥️ Console output</td>
</tr>
<tr>
<td><strong><code>::raidlist</code></strong></td>
<td><code>::raidlist</code></td>
<td>Opens a menu of active raids and teleports the player to the selected raid’s respawn tile.<br><sub>Source line 2279</sub></td>
<td>💬 Interactive</td>
</tr>
<tr>
<td><strong><code>::raids</code></strong></td>
<td><code>::raids</code></td>
<td>Teleports the player to the Chambers of Xeric recruitment board.<br><sub>Source line 1962</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::rdrops</code></strong></td>
<td><code>::rdrops</code></td>
<td>Reloads or reinitializes NPC drop tables.<br><sub>Source line 1933</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::region</code></strong></td>
<td><code>::region &lt;region_id&gt;</code></td>
<td>Teleports the player to the southwest origin tile of a region ID.<br><sub>Source line 1927</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::removeboost</code></strong></td>
<td><code>::removeboost</code></td>
<td>Lets you choose a boost to remove.<br><sub>Source line 1369</sub></td>
<td>💬 Interactive<br>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::replenish</code></strong></td>
<td><code>::replenish</code></td>
<td>Sets hitpoints and prayer points to very high values for testing.<br><sub>Source line 2051</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::restock</code></strong></td>
<td><code>::restock</code></td>
<td>Immediately restocks every shop.<br><sub>Source line 2548</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::run</code></strong><br><sub>Aliases: <code>::runenergy</code></sub></td>
<td><code>::run [amount]</code></td>
<td>Sets your run energy to your max or requested value.<br><sub>Source line 2042</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::setattr</code></strong></td>
<td><code>::setattr &lt;key&gt; &lt;value&gt;</code></td>
<td>Sets a temporary player attribute using a key and value.<br><sub>Source line 1311</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::sound</code></strong></td>
<td><code>::sound &lt;sound_id&gt;</code></td>
<td>Plays the requested sound effect for the player.<br><sub>Source line 2015</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::spellbook</code></strong></td>
<td><code>::spellbook &lt;0-3|name&gt;</code></td>
<td>Switches your spellbook to the requested book.<br><sub>Source line 1970</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::star</code></strong></td>
<td><code>::star</code></td>
<td>Opens an administrator menu to spawn a shooting star at a random or Wilderness location.<br><sub>Source line 210</sub></td>
<td>💬 Interactive</td>
</tr>
<tr>
<td><strong><code>::subareas</code></strong></td>
<td><code>::subareas</code></td>
<td>Displays the player’s current area and its registered subareas.<br><sub>Source line 1469</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::teleloc</code></strong></td>
<td><code>::teleloc &lt;destination_name...&gt;</code></td>
<td>Teleports to a named destination from the portal-teleport registry.<br><sub>Source line 2159</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::telespecific</code></strong></td>
<td><code>::telespecific &lt;region_x&gt; &lt;chunk_x&gt; &lt;region_y&gt; &lt;chunk_y&gt;</code></td>
<td>Teleports using region-and-chunk coordinate components.<br><sub>Source line 2205</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::testvarp</code></strong></td>
<td><code>::testvarp &lt;base_varp_id&gt;</code></td>
<td>Prints every varbit backed by the requested base varp to the server console.<br><sub>Source line 1723</sub></td>
<td>🖥️ Console output</td>
</tr>
<tr>
<td><strong><code>::tolerance</code></strong></td>
<td><code>::tolerance &lt;0|1&gt;</code></td>
<td>Enables or disables maximum player tolerance.<br><sub>Source line 1704</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::uninvite</code></strong></td>
<td><code>::uninvite &lt;player_name&gt;</code></td>
<td>Revoke beta access of a user.<br><sub>Source line 544</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::unlock</code></strong></td>
<td><code>::unlock &lt;username&gt;</code></td>
<td>Force-unlocks the selected online player.<br><sub>Source line 1653</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::varbits</code></strong></td>
<td><code>::varbits &lt;start_id&gt; &lt;end_id_exclusive&gt; &lt;value&gt;</code></td>
<td>Sets a range of varbits to the requested value.<br><sub>Source line 2431</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::worldboost</code></strong></td>
<td><code>::worldboost</code></td>
<td>Lets you choose boost to active.<br><sub>Source line 1344</sub></td>
<td>💬 Interactive<br>⚠️ High impact</td>
</tr>
</tbody>
</table>

</details>

<details>
<summary><strong>⚙️ Developer Commands</strong> — 73 definitions</summary>

<br>

<table>
<thead>
<tr>
<th width="20%">Command</th>
<th width="24%">Usage</th>
<th>Description</th>
<th width="14%">Notes</th>
</tr>
</thead>
<tbody>
<tr>
<td><strong><code>::addbirthdayreward</code></strong></td>
<td><code>::addbirthdayreward &lt;player_name&gt;</code></td>
<td>Adds a username to the birthday-event reward list.<br><sub>Source line 795</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::addloyaltypoints</code></strong></td>
<td><code>::addloyaltypoints &lt;points&gt; &lt;player_name&gt;</code></td>
<td>Adds loyalty points to a selected online player.<br><sub>Source line 2532</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::addslayerpoints</code></strong></td>
<td><code>::addslayerpoints &lt;points&gt; &lt;player_name&gt;</code></td>
<td>Adds slayer points to a selected online player.<br><sub>Source line 2521</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::analytics</code></strong></td>
<td><code>::analytics</code></td>
<td>Toggles analytics.<br><sub>Source line 1958</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::antiknox</code></strong></td>
<td><code>::antiknox</code></td>
<td>Toggles the global Antiknox development flag.<br><sub>Source line 695</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::b</code></strong><br><sub>Aliases: <code>::bank</code></sub></td>
<td><code>::b</code></td>
<td>Opens the bank.<br><sub>Source line 2454</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::barrows</code></strong></td>
<td><code>::barrows &lt;roll_count&gt; &lt;reward_potential&gt;</code></td>
<td>Rolls a chosen number of Barrows reward chests at a specified reward potential.<br><sub>Source line 769</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::bigpacket</code></strong></td>
<td><code>::bigpacket</code></td>
<td>Stress-tests outbound chat packets by sending randomized payloads up to the per-tick packet limit.<br><sub>Source line 1662</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::birthdayeventreload</code></strong></td>
<td><code>::birthdayeventreload</code></td>
<td>Reloads the birthday-event reward list from its backing data.<br><sub>Source line 791</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::ca</code></strong></td>
<td><code>::ca</code></td>
<td>Complete all combat achievements.<br><sub>Source line 1945</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::cerbinst</code></strong></td>
<td><code>::cerbinst</code></td>
<td>Creates a private Cerberus lair instance and moves the player into it.<br><sub>Source line 175</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::clearnullednpcs</code></strong></td>
<td><code>::clearnullednpcs</code></td>
<td>Finds dead NPCs in the player’s viewport and schedules their respawn when they remain stuck.<br><sub>Source line 559</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::clog</code></strong></td>
<td><code>::clog &lt;item_id&gt; [amount]</code></td>
<td>Adds an item and optional quantity to the player’s collection log.<br><sub>Source line 2114</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::completetask</code></strong></td>
<td><code>::completetask</code></td>
<td>Completes a slayer task.<br><sub>Source line 881</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::copyequipment</code></strong></td>
<td><code>::copyequipment &lt;player_name&gt;</code></td>
<td>Copies another player’s equipped items onto the executing player.<br><sub>Source line 1911</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::copyinv</code></strong></td>
<td><code>::copyinv &lt;player_name&gt;</code></td>
<td>Copies another player’s inventory onto the executing player.<br><sub>Source line 1896</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::cutscene</code></strong></td>
<td><code>::cutscene</code></td>
<td>Builds a temporary Scourge House instance and starts the Christmas cutscene.<br><sub>Source line 362</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::cycle</code></strong></td>
<td><code>::cycle</code></td>
<td>Toggles world-cycle debugging.<br><sub>Source line 866</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::defencemultiplier</code></strong></td>
<td><code>::defencemultiplier &lt;0.5-2.0&gt;</code></td>
<td>Sets the global PvP defence multiplier, clamped between 0.5 and 2.0.<br><sub>Source line 783</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::diaries</code></strong></td>
<td><code>::diaries</code></td>
<td>Completes every achievement diary task for the player.<br><sub>Source line 2504</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::dmgzuk</code></strong></td>
<td><code>::dmgzuk &lt;damage&gt;</code></td>
<td>Deals the specified amount of damage to TzKal-Zuk in the player’s active Inferno instance.<br><sub>Source line 342</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::emotes</code></strong></td>
<td><code>::emotes</code></td>
<td>Unlocks all of the emotes.<br><sub>Source line 2488</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::evilbob</code></strong></td>
<td><code>::evilbob</code></td>
<td>Teleports the player to Evil Bob’s random-event island.<br><sub>Source line 581</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::gamemode</code></strong></td>
<td><code>::gamemode</code></td>
<td>Prompts for a player and interactively changes their game mode.<br><sub>Source line 1749</sub></td>
<td>💬 Interactive<br>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::gg</code></strong></td>
<td><code>::gg</code></td>
<td>Teleports the player outside the Grotesque Guardians instance.<br><sub>Source line 503</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::god2</code></strong></td>
<td><code>::god2 &lt;bonus_value&gt;</code></td>
<td>Sets all your bonuses to a specified amount.<br><sub>Source line 1953</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::huntercheck</code></strong></td>
<td><code>::huntercheck</code></td>
<td>Toggles hunter-trap quantity validation.<br><sub>Source line 703</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::inferno</code></strong></td>
<td><code>::inferno</code></td>
<td>Teleports the player directly to the Inferno test location.<br><sub>Source line 359</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::ironman</code></strong></td>
<td><code>::ironman &lt;regular|ironman|ultimate|hardcore|group&gt; &lt;player_name&gt;</code></td>
<td>Sets the selected online player’s game mode from a supplied mode keyword.<br><sub>Source line 1325</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::itemdef-p</code></strong></td>
<td><code>::itemdef-p &lt;item_id&gt;</code></td>
<td>Pretty-prints an item definition as JSON to the server console.<br><sub>Source line 1852</sub></td>
<td>🖥️ Console output</td>
</tr>
<tr>
<td><strong><code>::js5duplicates</code></strong></td>
<td><code>::js5duplicates</code></td>
<td>Toggles filtering of duplicate JS5 requests.<br><sub>Source line 751</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::killme</code></strong></td>
<td><code>::killme</code></td>
<td>Immediately deals lethal damage to the executing player.<br><sub>Source line 1671</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::killshutdown</code></strong><br><sub>Aliases: <code>::killupdate</code></sub></td>
<td><code>::killshutdown</code></td>
<td>Cancels the currently scheduled server shutdown.<br><sub>Source line 1281</sub></td>
<td>🔐 Owner-only check<br>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::loyaltypoints</code></strong></td>
<td><code>::loyaltypoints &lt;amount&gt;</code></td>
<td>Sets your loyalty points to the defined value.<br><sub>Source line 1449</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::maxbank</code></strong></td>
<td><code>::maxbank</code></td>
<td>Sets your bank to a preset.<br><sub>Source line 1935</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::member</code></strong></td>
<td><code>::member &lt;player_name&gt;</code></td>
<td>Prompts with a rank menu and changes the selected online player’s member rank.<br><sub>Source line 1408</sub></td>
<td>💬 Interactive<br>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::multigfx</code></strong></td>
<td><code>::multigfx &lt;starting_projectile_id&gt;</code></td>
<td>Fires a grid of incrementing projectile IDs around the player for visual testing.<br><sub>Source line 757</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::multispawn</code></strong></td>
<td><code>::multispawn &lt;npc_id&gt; [radius]</code></td>
<td>Spawns a grid of the requested NPC around the player within an optional radius.<br><sub>Source line 826</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::music</code></strong></td>
<td><code>::music</code></td>
<td>Unlocks every music track for the player.<br><sub>Source line 2498</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::object</code></strong></td>
<td><code>::object &lt;object_id&gt; [type] [rotation]</code></td>
<td>Spawns an object underneath you.<br><sub>Source line 2057</sub></td>
<td>🔐 Owner-only check<br>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::poison</code></strong></td>
<td><code>::poison &lt;severity&gt;</code></td>
<td>Applies poison to the player using the specified toxin severity.<br><sub>Source line 1674</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::prayers</code></strong></td>
<td><code>::prayers</code></td>
<td>Unlocks Rigour, Augury, and Preserve for the player.<br><sub>Source line 2459</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::purgechunks</code></strong></td>
<td><code>::purgechunks</code></td>
<td>Toggles automatic chunk-purging diagnostics.<br><sub>Source line 699</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::questpoints</code></strong></td>
<td><code>::questpoints &lt;amount&gt;</code></td>
<td>Sets your quest points to the defined value.<br><sub>Source line 1440</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::removehome</code></strong></td>
<td><code>::removehome &lt;player_name&gt;</code></td>
<td>Removes home attribute from a player.<br><sub>Source line 1401</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::resetdiaries</code></strong></td>
<td><code>::resetdiaries</code></td>
<td>Resets every achievement diary task for the player.<br><sub>Source line 2512</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::resetecto</code></strong></td>
<td><code>::resetecto &lt;player_name&gt;</code></td>
<td>Resets the selected player’s Ectofuntus bone-processing attributes.<br><sub>Source line 574</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::resetfarming</code></strong></td>
<td><code>::resetfarming</code></td>
<td>Resets the player’s farming state.<br><sub>Source line 863</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::resetge</code></strong></td>
<td><code>::resetge</code></td>
<td>Resets the player’s existing Grand Exchange offers.<br><sub>Source line 756</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::rights</code></strong></td>
<td><code>::rights</code></td>
<td>Prompts for a player and interactively changes their privilege level.<br><sub>Source line 1794</sub></td>
<td>💬 Interactive<br>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::setadvent</code></strong></td>
<td><code>::setadvent &lt;day&gt; &lt;value&gt;</code></td>
<td>Sets the player’s Advent Calendar challenge value for a specified day.<br><sub>Source line 187</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::setlevelother</code></strong></td>
<td><code>::setlevelother [temp] &lt;skill|id&gt; &lt;level&gt;</code></td>
<td>Prompts for another player and sets or temporarily boosts one of their skills.<br><sub>Source line 1509</sub></td>
<td>💬 Interactive<br>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::setrafflewinner</code></strong></td>
<td><code>::setrafflewinner &lt;day&gt; &lt;player_name&gt;</code></td>
<td>Assigns the Advent Calendar raffle winner for a specified day.<br><sub>Source line 194</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::shufflepids</code></strong></td>
<td><code>::shufflepids</code></td>
<td>Shuffles all of the players&#x27; PIDs.<br><sub>Source line 1436</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::skipwave</code></strong></td>
<td><code>::skipwave &lt;wave&gt;</code></td>
<td>Skips the player’s Inferno instance to the specified wave.<br><sub>Source line 349</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::skotaltar</code></strong></td>
<td><code>::skotaltar</code></td>
<td>Teleports the player to the Skotizo altar test location.<br><sub>Source line 335</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::skotroom</code></strong></td>
<td><code>::skotroom</code></td>
<td>Teleports the player to the Skotizo room test location.<br><sub>Source line 339</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::slayerpoints</code></strong></td>
<td><code>::slayerpoints &lt;amount&gt;</code></td>
<td>Sets your slayer points to the defined value.<br><sub>Source line 1445</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::smoke</code></strong></td>
<td><code>::smoke [radius] [unrestricted]</code></td>
<td>Launches a smoke projectile at nearby attackable NPCs and kills each target on impact.<br><sub>Source line 848</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::spawning</code></strong></td>
<td><code>::spawning</code></td>
<td>Builds an 8×8 dynamic spawning test area and teleports the player to its center.<br><sub>Source line 1189</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::spec</code></strong></td>
<td><code>::spec [amount]</code></td>
<td>Sets your special energy to 100 or requested value.<br><sub>Source line 2006</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::sumonatask</code></strong></td>
<td><code>::sumonatask</code></td>
<td>Opens a menu to assign a selected Sumona boss task and choose its kill count.<br><sub>Source line 506</sub></td>
<td>💬 Interactive</td>
</tr>
<tr>
<td><strong><code>::superiorrate</code></strong></td>
<td><code>::superiorrate &lt;denominator&gt;</code></td>
<td>Sets a temporary personal superior-slayer spawn rate.<br><sub>Source line 746</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::task</code></strong></td>
<td><code>::task</code></td>
<td>Choose a slayer task.<br><sub>Source line 891</sub></td>
<td>💬 Interactive</td>
</tr>
<tr>
<td><strong><code>::teleparty</code></strong></td>
<td><code>::teleparty</code></td>
<td>Teleports every member of the current Chambers of Xeric raid party to the executing developer.<br><sub>Source line 716</sub></td>
<td>🔐 Owner-only check</td>
</tr>
<tr>
<td><strong><code>::testgfx</code></strong></td>
<td><code>::testgfx &lt;graphics_id&gt;</code></td>
<td>Performs the requested graphics.<br><sub>Source line 1988</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::toggleoptions</code></strong></td>
<td><code>::toggleoptions</code></td>
<td>Toggles live NPC option updating for the player.<br><sub>Source line 1241</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::update</code></strong><br><sub>Aliases: <code>::shutdown</code></sub></td>
<td><code>::update</code></td>
<td>Prompts for a tick delay and schedules a server shutdown.<br><sub>Source line 1265</sub></td>
<td>💬 Interactive<br>🔐 Owner-only check<br>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::var</code></strong></td>
<td><code>::var &lt;varp_id&gt; &lt;value&gt;</code></td>
<td>Sends a varp of the requested id and value.<br><sub>Source line 2456</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::wave</code></strong></td>
<td><code>::wave &lt;wave&gt;</code></td>
<td>Skips the active Fight Caves run to the specified wave.<br><sub>Source line 1256</sub></td>
<td>—</td>
</tr>
<tr>
<td><strong><code>::whitelist</code></strong></td>
<td><code>::whitelist &lt;player_name&gt;</code></td>
<td>Adds a player name to the runtime whitelist.<br><sub>Source line 712</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::whitelisting</code></strong></td>
<td><code>::whitelisting</code></td>
<td>Toggles username whitelist enforcement.<br><sub>Source line 708</sub></td>
<td>⚠️ High impact</td>
</tr>
<tr>
<td><strong><code>::xp</code></strong></td>
<td><code>::xp &lt;combat_rate&gt; &lt;skilling_rate&gt;</code></td>
<td>Sets your experience modifier to suggested value(s).<br><sub>Source line 1286</sub></td>
<td>—</td>
</tr>
</tbody>
</table>

</details>

---

## Maintenance Notes

When adding or changing a command:

1. Give every command a concise description in its constructor so it appears correctly in the in-game `::commands` journal.
2. Include a clear usage pattern for commands that accept arguments.
3. Keep aliases in the same `String[]` registration so they share privilege and behavior.
4. Validate argument counts before accessing `args[index]` to prevent malformed-command exceptions.
5. Keep destructive or development-only commands behind the narrowest appropriate privilege and world-profile checks.
6. Update this reference whenever command behavior, privilege, aliases, or syntax changes.

> [!NOTE]
> Commented-out command declarations were excluded. Runtime-generated commands and commands >registered in external modules require those source files to be documented completely.