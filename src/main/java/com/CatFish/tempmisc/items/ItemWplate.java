package com.CatFish.tempmisc.items;

import net.minecraft.item.Item;

public class ItemWplate extends Item {
    public ItemWplate() {
        super();
        this.setMaxDamage(3);
        this.setMaxStackSize(16);
        this.setNoRepair(); // 禁止修复
    }

    // onUse 待实现
}
