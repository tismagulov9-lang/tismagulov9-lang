package devil.ninga;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class NingaBridgeMod implements ClientModInitializer {

    private KeyBinding sneakKey;

    @Override
    public void onInitializeClient() {
        sneakKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.ninga.sneak",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_H,
            "key.categories.ninga"
        ));

        net.minecraft.client.MinecraftClient.getInstance().keyboard.setRepeatEvents(true);
        net.minecraft.client.MinecraftClient.getInstance().execute(() -> {
            net.minecraft.client.MinecraftClient mc = net.minecraft.client.MinecraftClient.getInstance();
            mc.execute(() -> mc.player.setSneaking(sneakKey.isPressed()));
        });
    }
}