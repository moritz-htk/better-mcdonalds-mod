package net.kyronis.better_mcdonalds_mod.common.entity;

import net.kyronis.better_mcdonalds_mod.common.registry.BMMItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class BMMItemDisplay extends ItemFrame {
    public BMMItemDisplay(EntityType<? extends BMMItemDisplay> type, Level level) {
        super(type, level);
    }

    public BMMItemDisplay(EntityType<? extends BMMItemDisplay> type, Level level, BlockPos pos, Direction direction) {
        super(type, level, pos, direction);
    }

    @Override
    protected AABB calculateBoundingBox(BlockPos blockPos, Direction direction) {
        return AABB.ofSize(
                Vec3.atCenterOf(pos).relative(direction, (1.0 / 16.0 - 1.0) / 2.0),
                direction.getAxis() == Direction.Axis.X ? 1.0 / 16.0 : 1.0,
                direction.getAxis() == Direction.Axis.Y ? 1.0 / 16.0 : 1.0,
                direction.getAxis() == Direction.Axis.Z ? 1.0 / 16.0 : 1.0);
    }

    @Override
    protected AABB getPopBox() {
        return getBoundingBox();
    }

    @Override
    public SoundEvent getBreakSound() {
        return SoundEvents.COPPER.breakSound().orElseThrow().value();
    }

    @Override
    public SoundEvent getPlaceSound() {
        return SoundEvents.COPPER.placeSound().orElseThrow().value();
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand, Vec3 location) {
        if (getItem().isEmpty() && isMap(player.getItemInHand(hand))) {
            return InteractionResult.CONSUME.withoutItem();
        }

        return super.interact(player, hand, location);
    }

    @Override
    protected ItemStack getFrameItemStack() {
        return BMMItems.ITEM_DISPLAY.createStack();
    }

    private static boolean isMap(ItemStack stack) {
        return stack.is(Items.MAP) || stack.is(Items.FILLED_MAP) || stack.has(DataComponents.MAP_ID);
    }
}