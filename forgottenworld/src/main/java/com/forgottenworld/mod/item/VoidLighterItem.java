package com.forgottenworld.mod.item;

import com.forgottenworld.mod.block.ForgottenBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class VoidLighterItem extends Item {

    public VoidLighterItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos pos = context.getBlockPos();
        BlockState state = world.getBlockState(pos);
        PlayerEntity player = context.getPlayer();

        if (state.getBlock() == ForgottenBlocks.THRESHOLD_FRAME) {
            if (!world.isClient()) {
                world.playSound(null, pos, SoundEvents.ITEM_FLINTANDSTEEL_USE,
                    SoundCategory.BLOCKS, 1.0f, world.getRandom().nextFloat() * 0.4f + 0.8f);
                state.getBlock().onUse(state, world, pos, player,
                    new BlockHitResult(context.getHitPos(), context.getSide(), pos, false));
                if (player != null && !player.isCreative()) {
                    context.getStack().damage(1, player, p -> p.sendToolBreakStatus(context.getHand()));
                }
            }
            return ActionResult.SUCCESS;
        }
        return ActionResult.PASS;
    }

    @Override
    public Text getName(ItemStack stack) {
        return Text.translatable("item.forgottenworld.void_lighter");
    }
}
