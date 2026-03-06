package com.forgottenworld.mod.item;

import com.forgottenworld.mod.sound.ForgottenSounds;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class EchoFragmentItem extends Item {

    private static final List<SoundEvent> ECHO_SOUNDS = List.of(
        ForgottenSounds.AMBIENT_WHISPER,
        ForgottenSounds.AMBIENT_HEARTBEAT,
        ForgottenSounds.AMBIENT_DISTANT_SCREAM,
        ForgottenSounds.AMBIENT_STATIC
    );

    public EchoFragmentItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient()) {
            int idx = world.getRandom().nextInt(ECHO_SOUNDS.size());
            world.playSound(null, user.getBlockPos(), ECHO_SOUNDS.get(idx),
                SoundCategory.PLAYERS, 0.6f + world.getRandom().nextFloat() * 0.4f,
                0.8f + world.getRandom().nextFloat() * 0.4f);
            if (!user.isCreative()) stack.decrement(1);
        }
        return TypedActionResult.success(stack);
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.translatable("item.forgottenworld.echo_fragment.tooltip"));
    }
}
