package net.lionarius.skinrestorer.fabric;

import net.fabricmc.api.ModInitializer;
import net.lionarius.skinrestorer.SkinRestorer;
import net.lionarius.skinrestorer.command.SkinPermissionCheck;
import net.lionarius.skinrestorer.compat.skinshuffle.SkinShuffleCompatibility;
import net.lionarius.skinrestorer.platform.Services;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public final class SkinRestorerFabric implements ModInitializer {
    public static final boolean FABRIC_API_LOADED = Services.PLATFORM.isModLoaded("fabric-api");

    @Override
    public void onInitialize() {
        SkinRestorer.onInitialize();

        if (FABRIC_API_LOADED)
            Registry.register(
                    BuiltInRegistries.PERMISSION_CHECK_TYPE, SkinPermissionCheck.ID, SkinPermissionCheck.MAP_CODEC);

        if (SkinShuffleCompatibility.shouldApply())
            net.lionarius.skinrestorer.fabric.compat.skinshuffle.SkinShuffleCompatibility.initialize();
    }
}
