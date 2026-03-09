package com.CatFish.tempmisc.items;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ItemWarmHelmet extends ItemArmor {
    public ItemWarmHelmet() {
        super(ArmorMaterial.CLOTH, 0, 0);
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
        return "tempmisc:textures/models/armor/warm_layer_1.png";
    }
}
