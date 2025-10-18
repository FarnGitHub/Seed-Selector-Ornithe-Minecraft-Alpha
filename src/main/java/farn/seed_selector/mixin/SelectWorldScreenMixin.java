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

	/*@Shadow
	protected String title = "Select world";

	@Shadow
	public abstract void m_7555169();8*/

	/*@Shadow
	protected Screen parent;

	@Unique
	public int page = 1;

	@Inject(method="<init>", at = @At("TAIL"))
	public void checkIfIsSelectWorldScreen(Screen parentSki, CallbackInfo ci) {
		if((SelectWorldScreen)(Object)this instanceof C_9092862) {
			this.parent = parentSki;
		} else if(parentSki instanceof SelectWorldScreen) {
			this.parent = ((SelectWorldScreenMixin)parentSki).parent;
		}
	}

	@Overwrite
	public void init() {
		title = "Select world (Page " + page + ")";
		File file = Minecraft.getRunDirectory();

		for(int i = 0; i < 5; ++i) {
			int worldId = (i + 1) + ((page - 1) * 5);
			NbtCompound nbtCompound = World.m_9312594(file, "World" + worldId);
			if (nbtCompound == null) {
				this.buttons.add(new ButtonWidget(i, this.width / 2 - 100, this.height / 6 + 24 * i, "- empty -"));
			} else {
				String string = "World " + worldId;
				long l = nbtCompound.getLong("SizeOnDisk");
				string = string + " (" + (float)(l / 1024L * 100L / 1024L) / 100.0F + " MB)";
				this.buttons.add(new ButtonWidget(i, this.width / 2 - 100, this.height / 6 + 24 * i, string));
			}
		}

		this.m_7555169();
		ButtonWidgetCustomSize backButtons = new ButtonWidgetCustomSize(7, this.width / 2 - 100, this.height / 6 + 24 * -1, 25, 20, "<");
		backButtons.active = page > 1 && !((SelectWorldScreen)(Object)this instanceof C_9092862);
		this.buttons.add(backButtons);
		ButtonWidgetCustomSize nextButtons = new ButtonWidgetCustomSize(8, this.width / 2 + 75, this.height / 6 + 24 * -1, 25, 20, ">");
		nextButtons.active = page < 10 && !((SelectWorldScreen)(Object)this instanceof C_9092862);
		this.buttons.add(nextButtons);
	}

	@Inject(method="buttonClicked", at = @At("HEAD"), cancellable = true)
	public void nextPageButtonHandler(ButtonWidget button, CallbackInfo ci) {
		if (!button.active) return;
		if(button.id == 7) {
			SelectWorldScreen newScreen = new SelectWorldScreen(this);
			((SelectWorldScreenMixin)(Object)newScreen).page = this.page - 1;
			this.minecraft.openScreen(newScreen);
			ci.cancel();
		} else if(button.id == 8) {
			SelectWorldScreen newScreen = new SelectWorldScreen(this);
			((SelectWorldScreenMixin)(Object)newScreen).page = this.page + 1;
			this.minecraft.openScreen(newScreen);
			ci.cancel();
		}
	}

	@ModifyArg(method="buttonClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/world/SelectWorldScreen;loadWorld(I)V"))
	public int redirectLoadWorld(int id) {
		return id + ((page - 1) * 5);
	}

	@ModifyReceiver(method = "buttonClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;openScreen(Lnet/minecraft/client/gui/screen/Screen;)V"))
	public Minecraft setPageDeleteWorldScreen(Minecraft instance, Screen screen) {
		if(screen instanceof C_9092862) {
			((SelectWorldScreenMixin)(Object)screen).page = this.page;
		}
		return instance;
	}*/

	@Inject(method="loadWorld", at = @At("HEAD"), cancellable = true)
	public void openSelectSeedScreen(int id, CallbackInfo ci) {
		if(this.getWorldName(id) == null) {
			this.minecraft.openScreen(new EnterSeedScreen(id, this));
			ci.cancel();
		}

	}

}
