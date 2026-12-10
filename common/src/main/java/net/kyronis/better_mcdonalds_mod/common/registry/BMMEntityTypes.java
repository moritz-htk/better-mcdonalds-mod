package net.kyronis.better_mcdonalds_mod.common.registry;

import net.blay09.mods.balm.world.entity.BalmEntityTypeRegistrar;
import net.kyronis.better_mcdonalds_mod.common.entity.BMMItemDisplay;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class BMMEntityTypes {
    public static Holder<EntityType<BMMItemDisplay>> ITEM_DISPLAY;

    public static void initialize(BalmEntityTypeRegistrar entityTypes) {
        ITEM_DISPLAY = entityTypes.register("item_display", () -> EntityType.Builder.<BMMItemDisplay>of(BMMItemDisplay::new, MobCategory.MISC).sized(0.5f, 0.5f).eyeHeight(0.0f).clientTrackingRange(10).noUpdateInterval().dontTrackDeltas().noLootTable()).asHolder();
    }
}