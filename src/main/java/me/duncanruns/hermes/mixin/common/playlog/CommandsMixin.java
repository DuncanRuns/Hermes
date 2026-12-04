package me.duncanruns.hermes.mixin.common.playlog;

import com.llamalad7.mixinextras.sugar.Local;
import me.duncanruns.hermes.playlog.PlayLogHelper;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(Commands.class)
public abstract class CommandsMixin {
    @Inject(method = "performCommand", at = @At(value = "INVOKE", target = "Lnet/minecraft/commands/Commands;executeCommandInContext(Lnet/minecraft/commands/CommandSourceStack;Ljava/util/function/Consumer;)V", shift = At.Shift.AFTER))
    //? if <=26.3 {
    /*private void onSuccessfulCommand(
            CallbackInfo ci,
            @Local(argsOnly = true) com.mojang.brigadier.ParseResults<CommandSourceStack> parseResults,
            @Local(argsOnly = true) String commandString
    ) {
        onSuccessfulCommand(commandString, parseResults.getContext().getSource());
    }
    *///?} else {
    private static void onSuccessfulCommand(
            CallbackInfo ci,
            @Local(argsOnly = true) CommandSourceStack commandSource,
            @Local(argsOnly = true) String commandString
    ) {
        onSuccessfulCommand(commandString, commandSource);
    }
    //?}

    @Unique
    private static void onSuccessfulCommand(String commandString, CommandSourceStack commandSource) {
        MinecraftServer server = commandSource.getServer();
        Optional.ofNullable(commandSource.getEntity())
                .filter(e -> e instanceof ServerPlayer)
                .ifPresent(entity -> PlayLogHelper.getPlayLog(server).ifPresent(p -> p.onCommand((ServerPlayer) entity, commandString)));
    }
}
