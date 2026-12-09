package dev.tastypommeslul.sizer.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
//? if >=26.4
//import dev.tastypommeslul.sizer.command.argument.ToggleOptionsType_26_4;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;
import dev.tastypommeslul.sizer.MultiVersionUtils;
import dev.tastypommeslul.sizer.SizerClient;
import dev.tastypommeslul.sizer.command.argument.ToggleOptions;
import dev.tastypommeslul.sizer.command.argument.ToggleOptionsType;
import dev.tastypommeslul.sizer.command.suggestion.ToggleOptionsSuggestion;

public class SizerCommands {
    public static LiteralArgumentBuilder<FabricClientCommandSource> mainCommand = ClientCommands.literal("sizer")
            .then(ClientCommands.literal("config").executes(SizerCommands::executeConfig))
            .then(ClientCommands.literal("size")
                    .then(ClientCommands.argument("scale", FloatArgumentType.floatArg(0.25f, 2f))
                            .executes(SizerCommands::executeSize)))
            .then(ClientCommands.literal("toggle")
                    .then(ClientCommands.argument("toggle",
                                    //? if <=26.3 {
                                    new ToggleOptionsType()
                                    //?} else
                                    //new ToggleOptionsType_26_4().toBrigadier()
                            )
                            .suggests(new ToggleOptionsSuggestion())
                            .executes(ctx -> {
                                ToggleOptions opt = ctx.getArgument("toggle", ToggleOptions.class);
                                opt.toggleConfigValue();
                                ctx.getSource().sendFeedback(Component.literal(opt + " set to " + opt.getReadable() + " (" + opt.getConfigValue() + ")"));
                                return Command.SINGLE_SUCCESS;
                            })));

    private static int executeSize(CommandContext<FabricClientCommandSource> ctx) {
        SizerClient.config.scale = ctx.getArgument("scale", Float.class);
        ctx.getSource().sendFeedback(Component.literal("Scale set to " + SizerClient.config.scale));
        return Command.SINGLE_SUCCESS;
    }

    private static int executeConfig(CommandContext<FabricClientCommandSource> ctx) {
        ctx.getSource().getClient().schedule(() -> MultiVersionUtils.setScreen(ctx.getSource().getClient(), SizerClient.configScreen(null)));
        return Command.SINGLE_SUCCESS;
    }
}