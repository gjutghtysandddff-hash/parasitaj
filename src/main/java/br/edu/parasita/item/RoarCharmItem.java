package br.edu.parasita.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.core.particles.ParticleTypes;

public class RoarCharmItem extends Item {
    public RoarCharmItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && level instanceof ServerLevel server) {
            for (Mob mob : server.getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(7.0))) {
                mob.setTarget(null);
                mob.knockback(1.8, player.getX() - mob.getX(), player.getZ() - mob.getZ());
            }
            server.sendParticles(ParticleTypes.SONIC_BOOM, player.getX(), player.getY() + 1.0,
                    player.getZ(), 1, 0, 0, 0, 0);
            player.getCooldowns().addCooldown(this, 160);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
