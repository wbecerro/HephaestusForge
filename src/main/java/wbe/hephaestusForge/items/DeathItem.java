package wbe.hephaestusForge.items;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import wbe.hephaestusForge.HephaestusForge;

import java.util.ArrayList;

public class DeathItem extends ItemStack {

    private HephaestusForge plugin = HephaestusForge.getInstance();

    public DeathItem() {
        super(HephaestusForge.config.deathItemMaterial);

        ItemMeta meta;
        if(hasItemMeta()) {
            meta = getItemMeta();
        } else {
            meta = Bukkit.getItemFactory().getItemMeta(HephaestusForge.config.deathItemMaterial);
        }

        meta.setDisplayName(HephaestusForge.config.deathItemName);

        ArrayList<String> lore = new ArrayList<>();
        for(String line : HephaestusForge.config.deathItemLore) {
            lore.add(line.replace("&", "§"));
        }
        meta.setLore(lore);

        meta.setMaxStackSize(64);

        if(HephaestusForge.config.deathItemGlow) {
            meta.addEnchant(Enchantment.MENDING, 1, true);
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        }

        NamespacedKey itemKey = new NamespacedKey(plugin, "DeathItem");
        meta.getPersistentDataContainer().set(itemKey, PersistentDataType.BOOLEAN, true);

        setItemMeta(meta);
    }
}
