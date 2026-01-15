package mc.nuoyuya.top.airswim.client;

import mc.nuoyuya.top.airswim.AirswimConfig;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.text.Text;

public class AirswimCommand {

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(ClientCommandManager.literal("swimair")
                .then(ClientCommandManager.literal("on")
                        .executes(context -> {
                            AirswimConfig.setRequireOxygen(true);
                            context.getSource().sendFeedback(Text.of("§a空中游泳现在需要氧气"));
                            return 1;
                        })
                )
                .then(ClientCommandManager.literal("off")
                        .executes(context -> {
                            AirswimConfig.setRequireOxygen(false);
                            context.getSource().sendFeedback(Text.of("§a空中游泳现在不需要氧气"));
                            return 1;
                        })
                )
                .executes(context -> {
                    String status = AirswimConfig.requireOxygen() ? "需要" : "不需要";
                    context.getSource().sendFeedback(Text.of("§e当前空中游泳状态: " + status + "氧气"));
                    return 1;
                })
        );
    }
}