package br.com.matiastgm.attributesetteritem.item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;

import java.util.Set;

/**
 * Fachada pública para leitura/alteração dos overrides.
 * Mantém 100% da API já usada pelo mod.
 */
public class ItemOverrides {

    // ====== API de consulta ======
    public static Double  baseDamageOf(ResourceLocation id)     { return ItemOverrideStore.getBaseDamage(id); }
    public static Double  attackSpeedOf(ResourceLocation id)    { return ItemOverrideStore.getAttackSpeed(id); }
    public static Integer maxDurabilityOf(ResourceLocation id)  { return ItemOverrideStore.getMaxDurability(id); }
    public static Double  armorOf(ResourceLocation id)          { return ItemOverrideStore.getArmor(id); }
    public static Double  armorToughnessOf(ResourceLocation id) { return ItemOverrideStore.getArmorToughness(id); }

    public static Set<ResourceLocation> allItems() {
        return ItemOverrideStore.allItems();
    }

    // ====== API de alteração (salva na hora) ======
    public static boolean setBaseDamage(MinecraftServer server, ResourceLocation id, double v) {
        if (!isValidItem(id)) return false;
        ItemOverrideStore.putBaseDamage(id, v);
        ItemOverrideStore.saveItem(server, id);
        return true;
    }

    public static boolean removeBaseDamage(MinecraftServer server, ResourceLocation id) {
        if (!isValidItem(id)) return false;
        ItemOverrideStore.removeBaseDamage(id);
        ItemOverrideStore.saveItem(server, id);
        return true;
    }

    public static boolean setAttackSpeed(MinecraftServer server, ResourceLocation id, double v) {
        if (!isValidItem(id)) return false;
        ItemOverrideStore.putAttackSpeed(id, v);
        ItemOverrideStore.saveItem(server, id);
        return true;
    }

    public static boolean removeAttackSpeed(MinecraftServer server, ResourceLocation id) {
        if (!isValidItem(id)) return false;
        ItemOverrideStore.removeAttackSpeed(id);
        ItemOverrideStore.saveItem(server, id);
        return true;
    }

    public static boolean setMaxDurability(MinecraftServer server, ResourceLocation id, int v) {
        if (!isValidItem(id)) return false;
        ItemOverrideStore.putMaxDurability(id, v);
        ItemOverrideStore.saveItem(server, id);
        return true;
    }

    public static boolean removeMaxDurability(MinecraftServer server, ResourceLocation id) {
        if (!isValidItem(id)) return false;
        ItemOverrideStore.removeMaxDurability(id);
        ItemOverrideStore.saveItem(server, id);
        return true;
    }

    public static boolean setArmor(MinecraftServer server, ResourceLocation id, double v) {
        if (!isValidItem(id)) return false;
        ItemOverrideStore.putArmor(id, v);
        ItemOverrideStore.saveItem(server, id);
        return true;
    }

    public static boolean removeArmor(MinecraftServer server, ResourceLocation id) {
        if (!isValidItem(id)) return false;
        ItemOverrideStore.removeArmor(id);
        ItemOverrideStore.saveItem(server, id);
        return true;
    }

    public static boolean setArmorToughness(MinecraftServer server, ResourceLocation id, double v) {
        if (!isValidItem(id)) return false;
        ItemOverrideStore.putArmorToughness(id, v);
        ItemOverrideStore.saveItem(server, id);
        return true;
    }

    public static boolean removeArmorToughness(MinecraftServer server, ResourceLocation id) {
        if (!isValidItem(id)) return false;
        ItemOverrideStore.removeArmorToughness(id);
        ItemOverrideStore.saveItem(server, id);
        return true;
    }

    // ====== IO (delegado) ======
    public static void loadAll(MinecraftServer server) { ItemOverrideStore.loadAll(server); }
    public static void saveAll(MinecraftServer server) { ItemOverrideStore.saveAll(server); }

    // ====== util ======
    private static boolean isValidItem(ResourceLocation id) {
        return BuiltInRegistries.ITEM.containsKey(id);
    }
}
