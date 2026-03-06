package com.forgottenworld.mod.item;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class JournalPageItem extends Item {

    public JournalPageItem(Settings settings) {
        super(settings);
    }

    public static ItemStack withContent(String pageKey, String preview) {
        ItemStack stack = new ItemStack(ForgottenItems.JOURNAL_PAGE);
        NbtCompound nbt = stack.getOrCreateNbt();
        nbt.putString("page_key", pageKey);
        nbt.putString("preview", preview);
        return stack;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (world.isClient()) {
            NbtCompound nbt = stack.getNbt();
            if (nbt != null && nbt.contains("preview")) {
                user.sendMessage(Text.of("§7§o" + nbt.getString("preview")), false);
            }
        }
        return TypedActionResult.success(stack);
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        NbtCompound nbt = stack.getNbt();
        if (nbt != null && nbt.contains("page_key")) {
            tooltip.add(Text.of("§8[" + nbt.getString("page_key") + "]"));
        }
        tooltip.add(Text.translatable("item.forgottenworld.journal_page.tooltip"));
    }

    @Override
    public Text getName(ItemStack stack) {
        NbtCompound nbt = stack.getNbt();
        if (nbt != null && nbt.contains("page_key")) {
            return Text.of("Journal Page — " + nbt.getString("page_key"));
        }
        return Text.translatable("item.forgottenworld.journal_page");
    }
}
