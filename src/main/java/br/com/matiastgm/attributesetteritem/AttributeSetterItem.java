package br.com.matiastgm.attributesetteritem;


import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(AttributeSetterItem.MODID)
public class AttributeSetterItem {

    // Define mod id in a common place for everything to reference
    public static final String MODID = "attributesetteritem";
    public static final Logger LOGGER = LogUtils.getLogger();


    public AttributeSetterItem() {
        // Registra os listeners comuns (eventos de jogo/servidor/comando)
        MinecraftForge.EVENT_BUS.register(new CommonEvents());
    }

}
