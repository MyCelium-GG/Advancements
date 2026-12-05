package my.celium.org.advancements.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import my.celium.org.advancements.AdvancementsMod;
import my.celium.org.advancements.client.AdvancementsScreenHooks;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import net.minecraft.network.chat.Component;

/** Draws the "click for details" hint on vanilla's advancements screen (this copy: 26.1 to 26.3). */
@Mixin(AdvancementsScreen.class)
public abstract class AdvancementsScreenHintMixin extends Screen {
    protected AdvancementsScreenHintMixin(Component title) {
        super(title);
    }

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void advancements$hint(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float a, CallbackInfo ci) {
        if (!my.celium.org.advancements.ModGate.on()) {
            return;
        }
        if (AdvancementsMod.isModEnabled() && AdvancementsMod.clickForDetails.get()) {
            AdvancementsScreenHooks.drawHint(gfx, font, width, height);
        }
    }
}
