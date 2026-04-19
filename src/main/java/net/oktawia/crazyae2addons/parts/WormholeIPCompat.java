package net.oktawia.crazyae2addons.parts;

import net.minecraft.server.level.ServerLevel;

public final class WormholeIPCompat {
    private WormholeIPCompat() {}

    public static boolean updateOrCreatePortalEntity(WormholeP2PTunnelPart part, ServerLevel sl) {
        return false;
    }

    public static void removePortalEntity(WormholeP2PTunnelPart part, ServerLevel sl) {}

    public static final class Events {}
}
