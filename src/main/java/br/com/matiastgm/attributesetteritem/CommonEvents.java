package br.com.matiastgm.attributesetteritem;

import br.com.matiastgm.attributesetteritem.item.ItemOverrides;
import br.com.matiastgm.attributesetteritem.item.command.ItemCommands;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class CommonEvents {

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent evt) {
        ItemOverrides.loadAll(evt.getServer()); // items
        AttributeSetterItem.LOGGER.info("[{}] Overrides carregados do disco.",
                AttributeSetterItem.MODID);
    }
    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent e){
        if (e.getEntity() instanceof ServerPlayer sp) {
        }
    }


    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent evt) {
        ItemCommands.register(evt.getDispatcher());
    }

    @SubscribeEvent
    public void onEntityJoin(EntityJoinLevelEvent evt) {
        if (evt.getLevel().isClientSide()) return;
        if (evt.getEntity() instanceof LivingEntity living) {
        }
    }

    @SubscribeEvent
    public void onLivingXpDrop(LivingExperienceDropEvent evt) {
        if (evt.getEntity().level().isClientSide()) return;

    }
}
