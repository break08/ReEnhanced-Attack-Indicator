package com.minenash.enhanced_attack_indicator;


import com.minenash.enhanced_attack_indicator.config.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.KineticWeapon;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import java.util.List;

import static net.minecraft.core.component.DataComponents.KINETIC_WEAPON;

@Mod(value = "enhanced_attack_indicator", dist = Dist.CLIENT)
public class EnhancedAttackIndicator {
	public EnhancedAttackIndicator(IEventBus modEventBus, ModContainer modContainer) {
		Config.HANDLER.load();
		modContainer.registerExtensionPoint(IConfigScreenFactory.class,
				(mod, parent) -> Config.HANDLER.generateGui().generateScreen(parent));
	}

	public static float getProgress(float weaponProgress) {
		LocalPlayer player = Minecraft.getInstance().player;
		ItemStack mainHand = player.getMainHandItem();
		ItemStack offHand = player.getOffhandItem();
		boolean weaponShouldShow = weaponProgress < 1 || Minecraft.getInstance().crosshairPickEntity instanceof LivingEntity le && le.isAlive() && player.getCurrentItemAttackStrengthDelay() > 5;

		if (Config.get().weaponCoolDownImportance == Config.WeaponCoolDownImportance.FIRST && weaponShouldShow)
			return weaponCooldown(mainHand.getItem(), weaponProgress);

		if (Config.get().showSleep) {
			int sleep = player.getSleepTimer();
			if (sleep > 0 && sleep <= 100)
				return sleep == 100 ? 2.0F : sleep / 100.0F;
		}

		if (Config.get().showBlockBreaking) {
			float breakingProgress = Minecraft.getInstance().gameMode.getDestroyStage();

			if (breakingProgress > 0)
				return breakingProgress / 10;
		}

		if (Config.get().showRangeWeaponDraw) {
			ItemStack stack = player.getUseItem();
			Item item = stack.getItem();

			if (item == Items.BOW) {
				float progress = BowItem.getPowerForTime(72000 - player.getUseItemRemainingTicks());
				return progress == 1.0F ? 2.0F : progress;
			}
			if (item == Items.CROSSBOW) {
				float progress = (stack.getUseDuration(player) - player.getUseItemRemainingTicks()) / (float) CrossbowItem.getChargeDuration(stack, player);
				return progress >= 1.0F ? 2.0F : progress;
			}
			if (item == Items.TRIDENT) {
				float progress = (stack.getUseDuration(player) - player.getUseItemRemainingTicks()) / 10.0F;
				return progress >= 1.0F ? 2.0F : progress;
			}
		}

		if (Config.get().showFoodAndPotions) {
			ItemStack stack = player.getUseItem();
			Item item = stack.getItem();
			if (item.components().has(DataComponents.FOOD) || item == Items.POTION) {
				float itemCooldown = (float) player.getUseItemRemainingTicks() / stack.getUseDuration(player);
				return itemCooldown == 0.0F ? 1.0F : itemCooldown;
			}
		}

		if (Config.get().showItemContainerFullness) {
			ItemStack stack = player.getMainHandItem();
			var container = stack.get(DataComponents.CONTAINER);
			if (container != null) {
				List<ItemStack> items = container.allItemsCopyStream().toList();
				int total = 0;
				int maxTotal = 64 * (27-items.size());
				for (ItemStack item : items) {
					total += item.getCount();
					maxTotal += item.getMaxStackSize();
				}
				float result = (float) total / maxTotal;
				return result == 1.0F ? 2.0F : result;
			}
			var bundle = stack.get(DataComponents.BUNDLE_CONTENTS);
			if (bundle != null) {
				int total = 0;
				for (ItemStackTemplate item : bundle.items())
					total += item.count();
				return total / 64F;
			}
		}


		if (Config.get().showSpearChargeAttackDurationRemaining){
			ItemStack stack = player.getActiveItem();
			KineticWeapon kw = stack.get(KINETIC_WEAPON);
			if (kw != null && player.isUsingItem() && kw.damageConditions().isPresent()) {
				float remain = (float) (kw.damageConditions().get().maxDurationTicks() - player.getTicksUsingItem()) / (kw.damageConditions().get().maxDurationTicks() - kw.delayTicks());
				return remain >= 1.0F ? 2.0F : remain;
			}
		}

		if (Config.get().weaponCoolDownImportance == Config.WeaponCoolDownImportance.MIDDLE && weaponShouldShow)
			return weaponCooldown(mainHand.getItem(), weaponProgress);

		if (Config.get().showItemCooldowns) {
			float cooldown = player.getCooldowns().getCooldownPercent(offHand, 0);
			if (cooldown != 0.0F)
				return cooldown;

			cooldown = player.getCooldowns().getCooldownPercent(mainHand, 0);
			if (cooldown != 0.0F)
				return cooldown;
		}

		if (Config.get().showRangeWeaponDraw && (mainHand.getItem() == Items.CROSSBOW && CrossbowItem.isCharged(mainHand)
				|| offHand.getItem() == Items.CROSSBOW && CrossbowItem.isCharged(mainHand)))
			return 2.0F;

		if (Config.get().weaponCoolDownImportance == Config.WeaponCoolDownImportance.LAST && weaponShouldShow)
			return weaponCooldown(mainHand.getItem(), weaponProgress);

		return 1.0F;

	}

	private static float weaponCooldown(Item item, float weaponProgress) {
		if (Config.get().disablePickaxesAndShovels && (item.getDescriptionId().contains("pickaxe") || item.getDescriptionId().contains("shovel")))
			return 1.0F;
		if (Config.get().disableAxes && item.getDescriptionId().contains("axe") && !item.getDescriptionId().contains("pickaxe"))
			return 1.0F;
		return weaponProgress == 1 ? 2 : weaponProgress;

	}

}
