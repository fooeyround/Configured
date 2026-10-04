# Settings
*All default values should show vanilla behavior.
If that is not the case, please submit a bug report.*

### motd `string`
Set the motd of the server on the fly.

### fakeHardcore `bool`
Make all player's hearts show up as hardcore (does not affect gameplay).

### disablePlayerConnectionsJoinMessage `string`
This is the message shown to the players who are barred from joining.

### disableEnd `bool`
Toggle the functionality of End Portals, *in any dimension*.

### disableEndPortalFrameFilling `bool`
Disables the interaction of Eyes of Ender with End Portal Frames.

### disableEyeOfEnderCasting `bool`
Stops players from being able to cast Eyes of Ender.

### disableEndGateways `bool`
Disables teleporting of any entity through End Gateways

### itemDespawnAge `int`
Set the item despawn age *in ticks*. By default, Minecraft sets this to 6000 ticks (5 minutes).

### simulationDistance `int`
Set the server's simulation distance on the fly.

### viewDistance `int`
Set the server's view distance on the fly.

### maxPlayers `int`
Set the max player count on the fly.

### maxPlayersFakeListing `int`
Set the max player count in the server listing and /list command; does not affect real max player count.

### spawnProtection `int`
Set the server's overworld spawn protection on the fly. (`-1` uses the vanilla value)

### locatorBarPlayerVisibility `enum`
> Variants:
> - `ALL`
> - `TEAM`
> - `TEAM_OR_BOTH_WITHOUT_TEAM`
> - `NO_OTHER_PLAYERS`

### playerDamageMultiplier `map`
Set a multiplier for some groups of damage types to players. This is useful for nerfing or buffing some game mechanics.
> Keys:
> - `end_crystal` Modify end crystal damage for players
> - `bad_respawn_point` Modify respawn anchor/bed damage for players
> - `tnt_minecart` Modify TNT Minecart damage for players

### playerConnections `enum`
Control who can join the server
> Variants:
> - `ALLOW_ALL` Vanilla default
> - `ALLOW_OPS` Allow only ops
> - `ALLOW_ONLY_NON_BLOCKED` Uses `playerConnectionBlockList` to determine who to block.

### playerConnectionBlockList `list`

### playerCombatCooldown `int`
Set the duration, *in ticks*, of the combat timer applied when players engage in PvP.
`0` disables the combat cooldown entirely.

### playerCombatCooldownForAttacker `bool`
Apply the combat cooldown to the attacking player when they damage another player.

### playerCombatCooldownForVictim `bool`
Apply the combat cooldown to the victim player when they are damaged by another player.

### playerCombatCooldownShowInActionBar `bool`
Display the remaining combat cooldown time in the player's action bar while they are in combat.

### playerCombatDisableElytra `bool`
Prevent players in combat from using Elytra flight while the combat cooldown is active.

### playerCombatDisableElytraFireworkRockets `bool`
Prevent players in combat from using Firework Rockets to boost Elytra flight while the combat cooldown is active.
