package dev.example.anchorpvp;

import net.minecraft.client.util.InputUtil;
import dev.example.anchorpvp.gui.ClickGuiScreen;
import dev.example.anchorpvp.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class AnchorPvPClient implements ClientModInitializer {
    public static final String MOD_ID = "anchorpvp";

    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        KeyBinding.Category category = KeyBinding.Category.create(
                Identifier.of(MOD_ID, "main")
        );
        KeyBinding openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.anchorpvp.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.wasPressed()) {
                if (client.currentScreen instanceof ClickGuiScreen) client.setScreen(null);
                else if (client.currentScreen == null) client.setScreen(new ClickGuiScreen());
            }
            ModuleManager.tick(client);
        });
    }
}
