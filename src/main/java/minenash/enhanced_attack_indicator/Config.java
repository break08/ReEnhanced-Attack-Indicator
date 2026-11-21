package minenash.enhanced_attack_indicator;

import net.minecraft.network.chat.Component;
import net.minecraftforge.common.ForgeConfigSpec;
import org.jetbrains.annotations.NotNull;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class Config {
    public enum WeaponCoolDownImportance { FIRST, MIDDLE, LAST;
        public @NotNull Component getTranslatedName() {
            return Component.translatable("enhanced_attack_indicator.configuration.enum.WeaponCoolDownImportance." + name());
        }
    }

    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.EnumValue<WeaponCoolDownImportance> WEAPON_COOL_DOWN_IMPORTANCE = BUILDER.defineEnum("weaponCoolDownImportance", WeaponCoolDownImportance.MIDDLE);
    public static final ForgeConfigSpec.BooleanValue DISABLE_PICKAXES_AND_SHOVELS = BUILDER.define("disablePickaxesAndShovels", true);
    public static final ForgeConfigSpec.BooleanValue DISABLE_AXES = BUILDER.define("disableAxes", false);
    public static final ForgeConfigSpec.BooleanValue SHOW_BLOCK_BREAKING = BUILDER.define("showBlockBreaking", true);
    public static final ForgeConfigSpec.BooleanValue SHOW_RANGE_WEAPON_DRAW = BUILDER.define("showRangeWeaponDraw", true);
    public static final ForgeConfigSpec.BooleanValue SHOW_ITEM_COOLDOWNS = BUILDER.define("showItemCooldowns", true);
    public static final ForgeConfigSpec.BooleanValue SHOW_FOOD_AND_POTIONS = BUILDER.define("showFoodAndPotions", true);

    public static final ForgeConfigSpec.BooleanValue SHOW_SLEEP = BUILDER.define("showSleep", true);
    // public static final ForgeConfigSpec.BooleanValue SHOW_ITEM_CONTAINER_FULLNESS = BUILDER.define("showItemContainerFullness", true);

    static final ForgeConfigSpec SPEC = BUILDER.build();

}