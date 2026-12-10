package net.lionarius.skinrestorer.forge;

import net.lionarius.skinrestorer.SkinRestorer;
import net.lionarius.skinrestorer.command.SkinPermissionCheck;
import net.lionarius.skinrestorer.compat.skinshuffle.SkinShuffleCompatibility;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

@Mod(SkinRestorer.MOD_ID)
@Mod.EventBusSubscriber(modid = SkinRestorer.MOD_ID)
public final class SkinRestorerForge {
    public SkinRestorerForge() {
        SkinRestorer.onInitialize();

        if (SkinShuffleCompatibility.shouldApply())
            net.lionarius.skinrestorer.forge.compat.skinshuffle.SkinShuffleCompatibility.initialize();
    }

    @SubscribeEvent
    public static void onRegister(RegisterEvent event) {
        event.register(Registries.PERMISSION_CHECK_TYPE, SkinPermissionCheck.ID, () -> SkinPermissionCheck.MAP_CODEC);
    }

    @SubscribeEvent
    public static void onCommandRegister(RegisterCommandsEvent event) {
        SkinRestorer.Events.onCommandRegister(event.getDispatcher());
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        SkinRestorer.Events.onServerStarted(event.getServer());
    }

    @SubscribeEvent
    public static void onServerStopped(ServerStoppedEvent event) {
        SkinRestorer.Events.onServerStopped(event.getServer());
    }
}
