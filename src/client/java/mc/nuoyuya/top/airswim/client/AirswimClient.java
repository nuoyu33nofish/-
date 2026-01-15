package mc.nuoyuya.top.airswim.client;

import mc.nuoyuya.top.airswim.AirSwimHandler;
import mc.nuoyuya.top.airswim.AirswimConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class AirswimClient implements ClientModInitializer {
    public static KeyBinding swimKeyBinding;
    public static KeyBinding swimUpKeyBinding;
    public static KeyBinding swimDownKeyBinding;

    private static boolean wasSwimming = false;

    @Override
    public void onInitializeClient() {
        // 注册按键
        swimKeyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.airswim.swim",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_P,
                "category.airswim.main"
        ));

        swimUpKeyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.airswim.swim_up",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_SPACE,
                "category.airswim.main"
        ));

        swimDownKeyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.airswim.swim_down",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT_SHIFT,
                "category.airswim.main"
        ));

        // 注册指令
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            AirswimCommand.register(dispatcher);
        });

        // Tick事件
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // 切换游泳
            while (swimKeyBinding.wasPressed()) {
                boolean newState = !AirswimConfig.isSwimming();
                AirswimConfig.setSwimming(newState);

                if (client.player != null) {
                    String message = newState ? "§a空中游泳已开启" : "§c空中游泳已关闭";
                    client.player.sendMessage(Text.of(message), false);

                    // 如果关闭游泳，恢复重力
                    if (!newState && wasSwimming) {
                        AirSwimHandler.disableAirSwim(client.player);
                    }
                }
                wasSwimming = newState;
            }

            // 更新垂直移动状态
            AirSwimHandler.setWantsToGoUp(swimUpKeyBinding.isPressed());
            AirSwimHandler.setWantsToGoDown(swimDownKeyBinding.isPressed());

            // 如果游泳被其他方式关闭，恢复重力
            if (client.player != null && wasSwimming && !AirswimConfig.isSwimming()) {
                AirSwimHandler.disableAirSwim(client.player);
                wasSwimming = false;
            }
        });

        System.out.println("Air Swim Client Mod Initialized!");
    }
}