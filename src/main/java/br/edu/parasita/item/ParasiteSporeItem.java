package br.edu.parasita.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ParasiteSporeItem extends Item {
    public ParasiteSporeItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            player.getPersistentData().putBoolean("parasita_infected", true);
            player.getPersistentData().putInt("parasita_nights", 0);
            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                    "§5O parasita despertou dentro de você..."), true);
            if (!player.getAbilities().instabuild) stack.shrink(1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
