package configured;


import com.mojang.authlib.GameProfile;
import dev.xpple.betterconfig.api.Config;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.dedicated.DedicatedServer;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Settings {

    /// Set the motd of the server on the fly.
    @Config public static String motd = "_";

    /// Make all player's hearts show up as hardcore (does not affect gameplay).
    @Config public static boolean fakeHardcore = false;

    /// This is the message shown to the players who are barred from joining.
    @Config public static String  disablePlayerConnectionsJoinMessage = "";

    /// Toggle the functionality of End Portals, *in any dimension*.
    @Config public static boolean disableEnd = false;

    // /// Toggle the functionality of End Portals in the Overworld
    //@Config public static boolean disableOverworldEndPortals = false;

    /// Disables the interaction of Eyes of Ender with End Portal Frames.
    @Config public static boolean disableEndPortalFrameFilling = false;

    /// Stops players from being able to cast Eyes of Ender.
    @Config public static boolean disableEyeOfEnderCasting = false;


    /// Disables teleporting of any entity through End Gateways
    @Config public static boolean disableEndGateways = false;

    /// Set the item despawn age *in ticks*. By default, Minecraft sets this to 6000 ticks (5 minutes).
    @Config public static int itemDespawnAge = 6000;

    /// Set the server's simulation distance on the fly.
    @Config(setter = @Config.Setter("setSimulationDistance")) public static int simulationDistance = 0;

    /// Set the server's view distance on the fly.
    @Config(setter = @Config.Setter("setViewDistance"))  public static int viewDistance = 0;

    /// Set the max player count on the fly.
    @Config public static int maxPlayers = -1;

    /// Set the max player count in the server listing and /list command; does not affect real max player count.
    @Config public static int maxPlayersFakeListing = -1;

    /// Set the server's overworld spawn protection on the fly. (`-1` uses the vanilla value)
    @Config public static int spawnProtection = -1;


    @Config public static SettingTypes.LocatorBarPlayerVisibility locatorBarPlayerVisibility = SettingTypes.LocatorBarPlayerVisibility.ALL;

    /// Set a multiplier for some groups of damage types to players. This is useful for nerfing or buffing some game mechanics.
    @Config public static Map<SettingTypes.PlayerDamageMultiplierType, Float> playerDamageMultiplier = new HashMap<>();


    /// Control who can join the server
    @Config public static SettingTypes.PlayerConnectionSetting playerConnections = SettingTypes.PlayerConnectionSetting.ALLOW_ALL;

    @Config(adder = @Config.Adder(value = "playerListAdder"), remover = @Config.Remover(value = "playerListRemover"), chatRepresentation = "playerListCustomChatRepresentation")
    public static ArrayList<String> playerConnectionBlockList = new ArrayList<>();

    /** Set the duration, *in ticks*, of the combat timer applied when players engage in PvP.
     * `0` disables the combat cooldown entirely.
     */
    @Config public static int playerCombatCooldown = 0;

    /// Apply the combat cooldown to the attacking player when they damage another player.
    @Config public static boolean playerCombatCooldownForAttacker = false;

    ///Apply the combat cooldown to the victim player when they are damaged by another player.
    @Config public static boolean playerCombatCooldownForVictim = false;

    /// Display the remaining combat cooldown time in the player's action bar while they are in combat.
    @Config public static boolean playerCombatCooldownShowInActionBar = false;

    /// Prevent players in combat from using Elytra flight while the combat cooldown is active.
    @Config public static boolean playerCombatDisableElytra = false;

    /// Prevent players in combat from using Firework Rockets to boost Elytra flight while the combat cooldown is active.
    @Config public static boolean playerCombatDisableElytraFireworkRockets = false;

//    @Config public static ArrayList<GameProfile> playerConnectionBlockListTwo = new ArrayList<>();




    public static void playerListAdder(String string) {
        if (Configured.MC_SERVER == null) throw new IllegalStateException("Minecraft Server reference should not be null in the context of running a configured command\nPlease report this as a bug!");
        Configured.MC_SERVER.services().nameToIdCache().get(string).ifPresent(playerConfigEntry -> {
            String id = playerConfigEntry.id().toString();
            if (!playerConnectionBlockList.contains(id)) {
                playerConnectionBlockList.add(id);
            }
        });
    }

    public static void playerListRemover(String string) {
        if (Configured.MC_SERVER == null) throw new IllegalStateException("Minecraft Server reference should not be null in the context of running a configured command\nPlease report this as a bug!");
        Configured.MC_SERVER.services().nameToIdCache().get(string).ifPresent(playerConfigEntry -> playerConnectionBlockList.remove(playerConfigEntry.id().toString()));
    }

    private static Component playerListCustomChatRepresentation() {
        if (Configured.MC_SERVER == null) throw new IllegalStateException("Minecraft Server reference should not be null in the context of running a configured command\nPlease report this as a bug!");
        MutableComponent text = Component.literal("[");
        for (int i = 0; i < playerConnectionBlockList.size(); i++) {
            final int j = i;
            Configured.MC_SERVER.services().nameToIdCache().get(UUID.fromString(playerConnectionBlockList.get(i))).ifPresent(playerConfigEntry -> {
                String name = playerConfigEntry.name();
                text.append(name);
                if (j != playerConnectionBlockList.size() - 1) text.append(", ");
            });


        }
        text.append("]");
        return text;
    }

    public static void setSimulationDistance(int value) {
        simulationDistance = value;
        if (value > 0) {
            Configured.MC_SERVER.getPlayerList().setSimulationDistance(value);
        } else {
            if (Configured.MC_SERVER instanceof DedicatedServer dedicatedServer) {
                dedicatedServer.setSimulationDistance(dedicatedServer.getProperties().simulationDistance.get());
            } else {
                Configured.LOGGER.error("Simulation Distance failed to reset in non-dedicated setting. Please use the video settings menu. If you are running a dedicated server, please report this as a bug.");
            }

        }
    }

    public static void setViewDistance(int value) {
        viewDistance = value;
        if (value > 0) {
            Configured.MC_SERVER.getPlayerList().setViewDistance(value);
        } else {
            if (Configured.MC_SERVER instanceof DedicatedServer dedicatedServer) {
                Configured.MC_SERVER.getPlayerList().setViewDistance(dedicatedServer.getProperties().viewDistance.get());
            } else {
                Configured.LOGGER.error("View Distance failed to reset in non-dedicated setting. Please use the video settings menu. If you are running a dedicated server, please report this as a bug.");
            }
        }
    }

    @Deprecated
    private static Component dedicatedServerOnly() {
        return Component.literal("This feature may only work correctly on a dedicated server.").withStyle(ChatFormatting.GOLD);
    }

    @Deprecated
    private static boolean isDedicated() {
        return Configured.MC_SERVER instanceof DedicatedServer;
    }

}
