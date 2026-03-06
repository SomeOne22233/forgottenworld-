package com.forgottenworld.mod.item;

import com.forgottenworld.mod.lore.LoreBooks;
import com.forgottenworld.mod.sound.ForgottenSounds;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class LoreBookItem extends Item {

    private final int chapter;

    public LoreBookItem(Settings settings, int chapter) {
        super(settings);
        this.chapter = chapter;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient()) {
            world.playSound(null, user.getBlockPos(),
                ForgottenSounds.LORE_BOOK_OPEN, SoundCategory.PLAYERS, 0.8f, 1.0f);

            ItemStack book = new ItemStack(net.minecraft.item.Items.WRITTEN_BOOK);
            net.minecraft.nbt.NbtCompound nbt = book.getOrCreateNbt();
            nbt.putString("title", LoreBooks.getTitle(chapter));
            nbt.putString("author", LoreBooks.getAuthor(chapter));
            nbt.putBoolean("resolved", true);

            NbtList pages = new NbtList();
            for (String page : LoreBooks.getPages(chapter)) {
                pages.add(NbtString.of(Text.Serialization.toJsonString(Text.of(page))));
            }
            nbt.put("pages", pages);

            user.sendMessage(Text.of("§5§o[" + LoreBooks.getTitle(chapter) + "]"), false);
            for (String page : LoreBooks.getPages(chapter)) {
                user.sendMessage(Text.of("§7" + page), false);
                user.sendMessage(Text.of("§8---"), false);
            }
        }
        return TypedActionResult.success(stack);
    }

    @Override
    public Text getName(ItemStack stack) {
        return Text.of("Forgotten Tome — Chapter " + chapter);
    }
}
