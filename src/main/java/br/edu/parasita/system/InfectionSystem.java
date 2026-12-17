package br.edu.parasita.system;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.core.particles.ParticleTypes;

@Mod.EventBusSubscriber(modid = "parasita")
public final class InfectionSystem {
    private InfectionSystem() {}

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        Level level = player.level();
        if (level.isClientSide || !(level instanceof ServerLevel server)) return;
        if (!player.getPersistentData().getBoolean("parasita_infected")) return;

        long dayTime = level.getDayTime() % 24000L;
        boolean night = dayTime >= 13000L && dayTime <= 23000L;
        if (night) {
            if (player.tickCount % 100 == 0) {
                server.sendParticles(ParticleTypes.PORTAL, player.getX(), player.getY() + 1.0,
                        player.getZ(), 8, .35, .5, .35, .02);
                player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                        "§5[Parasita] §dEstou acordado..."), true);
            }
            if (player.tickCount % 200 == 0) {
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 240, 0, true, false));
            }
        }

        if (player instanceof ServerPlayer serverPlayer && player.tickCount % 20 == 0) {
            serverPlayer.getPersistentData().putLong("parasita_last_tick", level.getGameTime());
        }
    }
}
