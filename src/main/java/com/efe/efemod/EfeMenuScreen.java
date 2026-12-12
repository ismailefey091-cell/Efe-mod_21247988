package com.efe.efemod;
​import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
​public class EfeMenuScreen extends Screen {
public EfeMenuScreen() {
super(Text.literal("Efe Mod Menu"));
}
​@Override
protected void init() {
int centerX = this.width / 2;
int centerY = this.height / 2;
​this.addDrawableChild(ButtonWidget.builder(getAutoTotemLabel(), button -> {
ModState.autoTotemEnabled = !ModState.autoTotemEnabled;
button.setMessage(getAutoTotemLabel());
}).dimensions(centerX - 100, centerY - 28, 200, 20).build());
​this.addDrawableChild(ButtonWidget.builder(getFpsBoosterLabel(), button -> {
ModState.fpsBoosterEnabled = !ModState.fpsBoosterEnabled;
applyFpsBooster();
button.setMessage(getFpsBoosterLabel());
}).dimensions(centerX - 100, centerY + 4, 200, 20).build());
}
​private void applyFpsBooster() {
if (this.client == null) {
return;
}
if (ModState.fpsBoosterEnabled) {
this.client.options.getEntityShadows().setValue(false);
this.client.options.getCloudRenderMode().setValue(net.minecraft.client.option.CloudRenderMode.OFF);
} else {
this.client.options.getEntityShadows().setValue(true);
}
this.client.options.write();
}
​private Text getAutoTotemLabel() {
return Text.literal("Auto Totem: " + (ModState.autoTotemEnabled ? "ON" : "OFF"));
}
​private Text getFpsBoosterLabel() {
return Text.literal("FPS Booster: " + (ModState.fpsBoosterEnabled ? "ON" : "OFF"));
}
​@Override
public void render(DrawContext context, int mouseX, int mouseY, float delta) {
super.render(context, mouseX, mouseY, delta);
context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 54, 0xFFFFFF);
}
​@Override
public boolean shouldPause() {
return false;
}
}
