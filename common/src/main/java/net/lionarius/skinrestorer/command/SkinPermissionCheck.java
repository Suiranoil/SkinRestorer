package net.lionarius.skinrestorer.command;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.lionarius.skinrestorer.SkinRestorer;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.util.StringRepresentable;

public enum SkinPermissionCheck implements PermissionCheck, StringRepresentable {
    ROOT("root"),
    SKIN("skin"),
    CONFIG("config"),
    TARGETS("targets");

    public static final Identifier ID = SkinRestorer.resourceLocation("command");
    public static final Codec<SkinPermissionCheck> CODEC = StringRepresentable.fromEnum(SkinPermissionCheck::values);
    public static final MapCodec<SkinPermissionCheck> MAP_CODEC = CODEC.fieldOf("check");

    private final String name;

    SkinPermissionCheck(String name) {
        this.name = name;
    }

    @Override
    public boolean check(PermissionSet permissions) {
        return switch (this) {
            case ROOT -> SKIN.check(permissions) || CONFIG.check(permissions);
            case SKIN -> {
                var config = SkinRestorer.getConfig().command();
                yield config.enabled() && hasPermissionLevel(permissions, config.permissionLevel());
            }
            case CONFIG -> CommandPermissionLevels.LEVEL_OWNERS.check(permissions);
            case TARGETS ->
                hasPermissionLevel(
                        permissions, SkinRestorer.getConfig().command().targetsPermissionLevel());
        };
    }

    @Override
    public MapCodec<SkinPermissionCheck> codec() {
        return MAP_CODEC;
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }

    private static boolean hasPermissionLevel(PermissionSet permissions, int level) {
        var check =
                switch (level) {
                    case 0 -> CommandPermissionLevels.LEVEL_ALL;
                    case 1 -> CommandPermissionLevels.LEVEL_MODERATORS;
                    case 2 -> CommandPermissionLevels.LEVEL_GAMEMASTERS;
                    case 3 -> CommandPermissionLevels.LEVEL_ADMINS;
                    default -> CommandPermissionLevels.LEVEL_OWNERS;
                };

        return check.check(permissions);
    }
}
