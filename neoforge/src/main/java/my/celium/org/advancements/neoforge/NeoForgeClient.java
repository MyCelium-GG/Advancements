package my.celium.org.advancements.neoforge;

import my.celium.org.advancements.client.AdvancementsClient;
import my.celium.org.advancements.client.TrackerHud;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import my.celium.org.advancements.neoforge.compat.HudEvents;
import net.neoforged.neoforge.common.NeoForge;

/** NeoForge client side: the tick and the tracker on the HUD. Only loaded on clients. */
final class NeoForgeClient {
    private NeoForgeClient() {
    }

    static void register(IEventBus modBus) {
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> AdvancementsClient.tick(Minecraft.getInstance()));
        HudEvents.afterHud(event -> TrackerHud.render(event.getGuiGraphics()));
    }
}
