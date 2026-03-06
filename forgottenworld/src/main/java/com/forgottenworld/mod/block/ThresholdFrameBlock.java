package com.forgottenworld.mod.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.forgottenworld.mod.sound.ForgottenSounds;

public class ThresholdFrameBlock extends Block {

    public ThresholdFrameBlock(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player,
                               BlockHitResult hit) {
        if (!world.isClient()) {
            // Check if ignited with cursed artifact — portal activation logic
            ItemStack held = player.getMainHandStack();
            if (held.getItem() == com.forgottenworld.mod.item.ForgottenItems.VOID_LIGHTER) {
                tryActivatePortal(world, pos);
                world.playSound(null, pos, ForgottenSounds.DIMENSION_ENTER,
                    SoundCategory.BLOCKS, 1.0f, 0.8f);
                return ActionResult.SUCCESS;
            }
        }
        return ActionResult.PASS;
    }

    private void tryActivatePortal(World world, BlockPos framePos) {
        // Try to find a 2x3 frame and fill with portal blocks
        // Check horizontal X-axis frame
        if (tryBuildPortal(world, framePos, true)) return;
        // Check horizontal Z-axis frame
        tryBuildPortal(world, framePos, false);
    }

    private boolean tryBuildPortal(World world, BlockPos pos, boolean xAxis) {
        // Find bottom-left of frame
        BlockPos base = findFrameCorner(world, pos, xAxis);
        if (base == null) return false;

        for (int y = 1; y <= 3; y++) {
            for (int h = 1; h <= 2; h++) {
                BlockPos fill = xAxis
                    ? base.add(h, y, 0)
                    : base.add(0, y, h);
                if (world.getBlockState(fill).isAir()) {
                    world.setBlockState(fill, ForgottenBlocks.THRESHOLD_PORTAL.getDefaultState());
                }
            }
        }
        return true;
    }

    private BlockPos findFrameCorner(World world, BlockPos pos, boolean xAxis) {
        // Simplified: just return pos offset as base — real implementation would validate full frame
        return pos.add(xAxis ? -1 : 0, -1, xAxis ? 0 : -1);
    }
}
