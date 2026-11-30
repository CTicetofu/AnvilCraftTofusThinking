package dev.anvilcraft.tofusthinking.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import dev.anvilcraft.tofusthinking.attachment.state.StateManager;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import java.util.Collection;
import java.util.List;

public final class AddonCommands {
    private static final SimpleCommandExceptionType ERROR_CLEAR_FAILED = new SimpleCommandExceptionType(
            Component.translatable("commands.anvilcraft_tofus_thinking.state.clear.failed")
    );

    public static void register(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(
                Commands.literal("anvilcraft_tofus_thinking")
                        .then(Commands.literal("state").requires(source -> source.hasPermission(2))
                                .then(Commands.literal("clear")
                                        .executes(ctx -> clearStates(ctx.getSource(), List.of(ctx.getSource().getEntityOrException())))
                                        .then(Commands.argument("targets", EntityArgument.entities())
                                                .executes(ctx -> clearStates(ctx.getSource(), EntityArgument.getEntities(ctx, "targets"))))))
        );
    }

    private static int clearStates(CommandSourceStack source, Collection<? extends Entity> targets) throws CommandSyntaxException {
        int count = 0;
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity living && StateManager.clearStates(living)) {
                count++;
            }
        }

        if (count == 0) {
            throw ERROR_CLEAR_FAILED.create();
        }
        if (targets.size() == 1) {
            Entity target = targets.iterator().next();
            source.sendSuccess(() -> Component.translatable("commands.anvilcraft_tofus_thinking.state.clear.success.single", target.getDisplayName()), true);
        } else {
            int cleared = count;
            source.sendSuccess(() -> Component.translatable("commands.anvilcraft_tofus_thinking.state.clear.success.multiple", cleared), true);
        }
        return count;
    }
}
