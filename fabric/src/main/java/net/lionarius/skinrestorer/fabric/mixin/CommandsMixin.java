package net.lionarius.skinrestorer.fabric.mixin;

import com.mojang.brigadier.CommandDispatcher;
import net.lionarius.skinrestorer.SkinRestorer;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Commands.class)
public abstract class CommandsMixin {
    @Inject(
            method = "registerVanillaCommands",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/server/commands/AdvancementCommands;register(Lcom/mojang/brigadier/CommandDispatcher;)V"))
    private static void init(
            CommandDispatcher<CommandSourceStack> dispatcher,
            Commands.CommandSelection environment,
            CommandBuildContext commandRegistryAccess,
            CallbackInfo ci) {
        SkinRestorer.Events.onCommandRegister(dispatcher);
    }
}
