package farn.seed_selector.gui;

import java.io.File;
import java.util.Random;

import net.minecraft.client.Minecraft;

import net.minecraft.client.SurvivalInteractionManager;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.world.World;
import org.lwjgl.input.Keyboard;

public class EnterSeedScreen extends Screen {
	private final int worldId;
	private TextFieldWidget seedTextbox;
	private final Screen parent;
	public static byte winterMode = 0;

	public EnterSeedScreen(int id, Screen parent) {
		this.worldId = id;
		this.parent = parent;
		winterMode = 0;
	}

	public void init() {
		Keyboard.enableRepeatEvents(true);
		this.buttons.clear();
		this.buttons.add(new ButtonWidgetCustom(0, this.width / 2 - 100, this.height / 4 + 72, 200, 20, getWinterModeText(winterMode)));
		this.buttons.add(new ButtonWidgetCustom(1, this.width / 2 - 100, this.height / 4 + 128, 100, 20, "Create World"));
		this.buttons.add(new ButtonWidgetCustom(2, this.width / 2, this.height / 4 + 128, 100, 20, "Cancel"));
		this.seedTextbox = new TextFieldWidget(this.textRenderer, this.width / 2 - 100, this.height / 16 + 64, 200, 20, "");
	}

	public void removed() {
		Keyboard.enableRepeatEvents(false);
	}

	protected void buttonClicked(ButtonWidget button) {
		switch (button.id) {
			case 0:
				++winterMode;
				if(winterMode > 2 || winterMode < 0) {
					winterMode = 0;
				}
				button.message = getWinterModeText(winterMode);
				break;
			case 1:
				long seed = (new Random()).nextLong();
				if(!this.seedTextbox.getText().isEmpty()) {
					try {
						long j4 = Long.parseLong(this.seedTextbox.getText());
						if(j4 != 0L) {
							seed = j4;
						}
					} catch (NumberFormatException numberFormatException6) {
						seed = this.seedTextbox.getText().hashCode();
					}
				}

				this.minecraft.openScreen(null);
				this.minecraft.interactionManager = new SurvivalInteractionManager(this.minecraft);
				this.startWorldWithCustomSeed("World" + this.worldId, seed);
				this.minecraft.openScreen(null);
				break;
			case 2:
				this.minecraft.openScreen(this.parent);
				break;
		}

	}

	protected void keyPressed(char character, int key) {
		this.seedTextbox.textboxKeyTyped(character, key);
	}

	protected void mouseClicked(int i1, int i2, int i3) {
		super.mouseClicked(i1, i2, i3);
		this.seedTextbox.mouseClicked(i1, i2, i3);
	}

	private void startWorldWithCustomSeed(String string1, long j2) {
		this.minecraft.setWorld(null);
		System.gc();
		World world = new World(new File(Minecraft.getWorkingDirectory(), "saves"), string1, j2);
		if(winterMode >= 1)
			world.snowCovered = winterMode == 2;
		this.minecraft.setWorld(world, "Generating level");
	}

	public void render(int mouseX, int mouseY, float renderPartialTick) {
		this.renderBackground();
		this.drawCenteredString(this.textRenderer, "Enter Seed", this.width / 2, 60, 10526880);
		this.seedTextbox.drawTextBox();
		super.render(mouseX, mouseY, renderPartialTick);
	}

	private String getWinterModeText(byte i) {
		String base = "Winter Mode: ";
		switch (i) {
			case 1:
				return base + "OFF";
			case 2:
				return base + "ON";
			default:
				return base + "Random";
		}
	}
}
