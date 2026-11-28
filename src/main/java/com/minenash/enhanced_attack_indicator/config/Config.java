package com.minenash.enhanced_attack_indicator.config;

import com.minenash.enhanced_attack_indicator.EnhancedAttackIndicator;
import dev.isxander.yacl3.api.NameableEnum;
import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.autogen.AutoGen;
import dev.isxander.yacl3.config.v2.api.autogen.Boolean;
import dev.isxander.yacl3.config.v2.api.autogen.EnumCycler;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class Config {

    public static final ConfigClassHandler<Config> HANDLER = ConfigClassHandler.createBuilder(Config.class)
            .id(Identifier.fromNamespaceAndPath("enhanced_attack_indicator", "config"))
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                    .setPath(FabricLoader.getInstance().getConfigDir().resolve("enhanced_attack_indicator.json5"))
                    .setJson5(true)
                    .build())
            .build();

    public static Config get(){
        return HANDLER.instance();
    }

    public enum WeaponCoolDownImportance implements NameableEnum {
        FIRST, MIDDLE, LAST;

        @Override
        public Component getDisplayName() {
            return Component.translatable("yacl3.config.stfu:config.weaponCoolDownImportance." + name().toLowerCase());
        }
    }

    @AutoGen(category = "normal")
    @EnumCycler
    @SerialEntry
    public WeaponCoolDownImportance weaponCoolDownImportance = WeaponCoolDownImportance.MIDDLE;

    @AutoGen(category = "normal")
    @Boolean
    @SerialEntry
    public boolean disablePickaxesAndShovels = true;

    @AutoGen(category = "normal")
    @Boolean
    @SerialEntry
    public boolean disableAxes = false;

    @AutoGen(category = "normal")
    @Boolean
    @SerialEntry
    public  boolean showBlockBreaking = true;

    @AutoGen(category = "normal")
    @Boolean
    @SerialEntry
    public  boolean showRangeWeaponDraw = true;

    @AutoGen(category = "normal")
    @Boolean
    @SerialEntry
    public  boolean showItemCooldowns = true;

    @AutoGen(category = "normal")
    @Boolean
    @SerialEntry
    public  boolean showFoodAndPotions = true;

    @AutoGen(category = "normal")
    @Boolean
    @SerialEntry
    public  boolean showSleep = true;

    @AutoGen(category = "normal")
    @Boolean
    @SerialEntry
    public  boolean showItemContainerFullness = true;

    // Custom
    @AutoGen(category = "normal")
    @Boolean
    @SerialEntry
    public  boolean showSpearChargeAttackDurationRemaining = true;
}
