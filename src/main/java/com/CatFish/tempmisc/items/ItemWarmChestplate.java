package com.CatFish.tempmisc.items;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ItemWarmChestplate extends ItemArmor {
    public ItemWarmChestplate() {
        super(ArmorMaterial.CLOTH, 0, 1);
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
        return "tempmisc:textures/models/armor/warm_layer_1.png";
    }
}
