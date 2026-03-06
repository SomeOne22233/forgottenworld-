package com.forgottenworld.mod.item;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.StructureTags;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class LostCompassItem extends Item {

    public LostCompassItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient()) {
            BlockPos found = world.locateStructure(StructureTags.VILLAGE, user.getBlockPos(), 100, false);
            if (found != null) {
                user.sendMessage(Text.translatable("item.forgottenworld.lost_compass.found",
                    found.getX(), found.getY(), found.getZ()), true);
                stack.getOrCreateNbt().putIntArray("TargetPos",
                    new int[]{found.getX(), found.getY(), found.getZ()});
            } else {
                user.sendMessage(Text.translatable("item.forgottenworld.lost_compass.none"), true);
            }
        }
        return TypedActionResult.success(stack);
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.translatable("item.forgottenworld.lost_compass.tooltip"));
    }
}
