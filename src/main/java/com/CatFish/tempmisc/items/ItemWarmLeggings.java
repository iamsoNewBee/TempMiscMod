package com.CatFish.tempmisc.items;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ItemWarmLeggings extends ItemArmor {
    public ItemWarmLeggings() {
        super(ArmorMaterial.CLOTH, 0, 2);
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
        return "tempmisc:textures/models/armor/warm_layer_2.png";
    }
}
