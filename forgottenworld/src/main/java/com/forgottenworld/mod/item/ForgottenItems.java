package com.forgottenworld.mod.item;

import com.forgottenworld.mod.ForgottenWorldMod;
import com.forgottenworld.mod.block.ForgottenBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ForgottenItems {

    public static final RegistryKey<ItemGroup> FORGOTTEN_GROUP_KEY =
        RegistryKey.of(Registries.ITEM_GROUP.getKey(), new Identifier(ForgottenWorldMod.MOD_ID, "forgotten_world"));

    public static final ItemGroup FORGOTTEN_GROUP = Registry.register(
        Registries.ITEM_GROUP, FORGOTTEN_GROUP_KEY,
        FabricItemGroup.builder()
            .displayName(Text.translatable("itemgroup.forgottenworld.forgotten_world"))
            .icon(() -> new ItemStack(VOID_SHARD))
            .entries((ctx, entries) -> {
                entries.add(VOID_SHARD);
                entries.add(VOID_LIGHTER);
                entries.add(WATCHERS_EYE);
                entries.add(LOST_COMPASS);
                entries.add(ECHO_FRAGMENT);
                entries.add(LORE_BOOK_I);
                entries.add(LORE_BOOK_II);
                entries.add(LORE_BOOK_III);
                entries.add(LORE_BOOK_IV);
                entries.add(LORE_BOOK_V);
                entries.add(JOURNAL_PAGE);
                entries.add(new ItemStack(ForgottenBlocks.FORGOTTEN_STONE));
                entries.add(new ItemStack(ForgottenBlocks.FORGOTTEN_WOOD));
                entries.add(new ItemStack(ForgottenBlocks.VOID_MOSS));
                entries.add(new ItemStack(ForgottenBlocks.ECHO_GLASS));
                entries.add(new ItemStack(ForgottenBlocks.ETCHED_STONE));
                entries.add(new ItemStack(ForgottenBlocks.THRESHOLD_FRAME));
            })
            .build()
    );

    public static final Item VOID_SHARD = register("void_shard", new Item(new Item.Settings().maxCount(16)));
    public static final Item VOID_LIGHTER = register("void_lighter", new VoidLighterItem(new Item.Settings().maxCount(1).maxDamage(8)));
    public static final Item WATCHERS_EYE = register("watchers_eye", new WatchersEyeItem(new Item.Settings().maxCount(1)));
    public static final Item LOST_COMPASS = register("lost_compass", new LostCompassItem(new Item.Settings().maxCount(1)));
    public static final Item ECHO_FRAGMENT = register("echo_fragment", new EchoFragmentItem(new Item.Settings().maxCount(4)));
    public static final Item LORE_BOOK_I   = register("lore_book_i",   new LoreBookItem(new Item.Settings().maxCount(1), 1));
    public static final Item LORE_BOOK_II  = register("lore_book_ii",  new LoreBookItem(new Item.Settings().maxCount(1), 2));
    public static final Item LORE_BOOK_III = register("lore_book_iii", new LoreBookItem(new Item.Settings().maxCount(1), 3));
    public static final Item LORE_BOOK_IV  = register("lore_book_iv",  new LoreBookItem(new Item.Settings().maxCount(1), 4));
    public static final Item LORE_BOOK_V   = register("lore_book_v",   new LoreBookItem(new Item.Settings().maxCount(1), 5));
    public static final Item JOURNAL_PAGE  = register("journal_page",  new JournalPageItem(new Item.Settings().maxCount(1)));

    public static final Item FORGOTTEN_STONE_ITEM  = registerBlock("forgotten_stone",  ForgottenBlocks.FORGOTTEN_STONE);
    public static final Item FORGOTTEN_WOOD_ITEM   = registerBlock("forgotten_wood",   ForgottenBlocks.FORGOTTEN_WOOD);
    public static final Item VOID_MOSS_ITEM        = registerBlock("void_moss",        ForgottenBlocks.VOID_MOSS);
    public static final Item ECHO_GLASS_ITEM       = registerBlock("echo_glass",       ForgottenBlocks.ECHO_GLASS);
    public static final Item ETCHED_STONE_ITEM     = registerBlock("etched_stone",     ForgottenBlocks.ETCHED_STONE);
    public static final Item THRESHOLD_FRAME_ITEM  = registerBlock("threshold_frame",  ForgottenBlocks.THRESHOLD_FRAME);

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(ForgottenWorldMod.MOD_ID, name), item);
    }

    private static Item registerBlock(String name, net.minecraft.block.Block block) {
        return Registry.register(Registries.ITEM, new Identifier(ForgottenWorldMod.MOD_ID, name), new BlockItem(block, new Item.Settings()));
    }

    public static void register() {
        ForgottenWorldMod.LOGGER.info("[Forgotten World] Registering items...");
    }
}
