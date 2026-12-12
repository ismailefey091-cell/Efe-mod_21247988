package com.efe.efemod;
​import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;
​public class EfeModClient implements ClientModInitializer {
private static KeyBinding openMenuKey;
​@Override
public void onInitializeClient() {
openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
"key.efemod.menu",
InputUtil.Type.KEYSYM,
GLFW.GLFW_KEY_RIGHT_SHIFT,
KeyBinding.Category.MISC
));
​ClientTickEvents.END_CLIENT_TICK.register(client -> {
if (client.player == null) {
return;
}
​while (openMenuKey.wasPressed()) {
client.setScreen(new EfeMenuScreen());
}
​if (ModState.autoTotemEnabled) {
handleAutoTotem(client);
}
});
}
​private void handleAutoTotem(net.minecraft.client.MinecraftClient client) {
if (client.player == null || client.interactionManager == null) {
return;
}
​ItemStack offhandStack = client.player.getStackInHand(Hand.OFF_HAND);
if (offhandStack.isOf(Items.TOTEM_OF_UNDYING)) {
return;
}
​PlayerInventory inventory = client.player.getInventory();
int totemSlot = -1;
for (int i = 0; i < PlayerInventory.MAIN_SIZE; i++) {
if (inventory.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
totemSlot = i;
break;
}
}
​if (totemSlot == -1) {
return;
}
​int syncId = client.player.playerScreenHandler.syncId;
int containerSlot = totemSlot < 9 ? totemSlot + 36 : totemSlot;
​client.interactionManager.clickSlot(syncId, containerSlot, 0, SlotActionType.PICKUP, client.player);
client.interactionManager.clickSlot(syncId, 45, 0, SlotActionType.PICKUP, client.player);
if (!client.player.currentScreenHandler.getCursorStack().isEmpty()) {
client.interactionManager.clickSlot(syncId, containerSlot, 0, SlotActionType.PICKUP, client.player);
}
}
}
