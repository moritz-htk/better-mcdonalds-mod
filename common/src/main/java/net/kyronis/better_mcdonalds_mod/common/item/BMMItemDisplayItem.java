package net.kyronis.better_mcdonalds_mod.common.item;

import net.kyronis.better_mcdonalds_mod.common.entity.BMMItemDisplay;
import net.kyronis.better_mcdonalds_mod.common.registry.BMMEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

public class BMMItemDisplayItem extends Item {
    public BMMItemDisplayItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Direction direction = context.getClickedFace();
        BlockPos pos = context.getClickedPos().relative(direction);
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();

        if (!level.isInsideBuildHeight(pos) || (player != null && !player.mayUseItemAt(pos, direction, stack))) {
            return InteractionResult.FAIL;
        }

        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }

        BMMItemDisplay display = new BMMItemDisplay(BMMEntityTypes.ITEM_DISPLAY.value(), serverLevel, pos, direction);
        EntityType.<BMMItemDisplay>createDefaultStackConfig(serverLevel, stack, player).apply(display);

        if (!display.canBePlaced() || !serverLevel.addFreshEntity(display)) {
            return InteractionResult.CONSUME;
        }

        display.playPlacementSound();
        serverLevel.gameEvent(player, GameEvent.ENTITY_PLACE, display.position());
        stack.consume(1, player);
        return InteractionResult.SUCCESS;
    }
}