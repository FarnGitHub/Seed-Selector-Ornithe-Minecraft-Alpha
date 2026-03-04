package farn.seed_selector.mixin;

import farn.seed_selector.gui.EnterSeedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SelectWorldScreen.class)
public abstract class SelectWorldScreenMixin extends Screen {

	@Shadow
	protected abstract String getWorldName(int index);

	@Inject(method="selectWorld", at = @At("HEAD"), cancellable = true)
	public void openSelectSeedScreen(int id, CallbackInfo ci) {
		if(this.getWorldName(id) == null) {
			this.minecraft.openScreen(new EnterSeedScreen(id, this));
			ci.cancel();
		}
	}

}
