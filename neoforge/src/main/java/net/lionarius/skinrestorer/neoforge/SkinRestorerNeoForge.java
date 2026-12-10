package net.lionarius.skinrestorer.neoforge;

import net.lionarius.skinrestorer.SkinRestorer;
import net.lionarius.skinrestorer.command.SkinPermissionCheck;
import net.lionarius.skinrestorer.compat.skinshuffle.SkinShuffleCompatibility;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(SkinRestorer.MOD_ID)
@EventBusSubscriber(modid = SkinRestorer.MOD_ID)
public final class SkinRestorerNeoForge {
    public SkinRestorerNeoForge() {
        SkinRestorer.onInitialize();

        if (SkinShuffleCompatibility.shouldApply())
            net.lionarius.skinrestorer.neoforge.compat.skinshuffle.SkinShuffleCompatibility.initialize();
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
