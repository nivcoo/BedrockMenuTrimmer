package fr.nivcoo.bedrockmenutrimmer;

import org.bukkit.entity.Player;
import org.geysermc.floodgate.api.FloodgateApi;

public final class BedrockUtil {
    private BedrockUtil() {}

    public static boolean isBedrock(Player player) {
        if (!BedrockMenuTrimmer.get().isFloodgatePresent()) return false;
        return FloodgateApi.getInstance().isFloodgatePlayer(player.getUniqueId());
    }
}
