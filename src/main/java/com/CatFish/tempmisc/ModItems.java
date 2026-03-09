package com.CatFish.tempmisc;

import com.CatFish.tempmisc.items.*;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemFood;
import net.minecraftforge.common.util.EnumHelper;

public class ModItems {
    // 普通物品
    public static Item raw_beryllium;
    public static Item temp;
    public static Item waterIcon;
    public static Item sanIcon;
    public static Item lungIcon;
    public static Item sleepIcon;
    public static Item handIcon;
    public static Item night;
    public static Item handIcon2;
    public static Item usedIcon;
    public static Item whelemt;
    public static Item wplate;               // 线圈（耐久3）
    public static Item spindle_whorl;        // 麻线圈（耐久3）
    public static Item pige1;                 // 压制兽皮（耐久2）
    public static Item pige2;                 // 压制毛皮（耐久2）
    public static Item silt;
    public static Item konjac_flour;
    public static Item rottenbottle;
    public static Item rottenbucket;

    // 食物
    public static Item ice_cream;
    public static Item rottenwan;
    public static Item konjac_strips;
    public static Item konjac_spicy_strips;

    // 盔甲
    public static Item warmhelmet;
    public static Item warmplate;
    public static Item warmlegs;
    public static Item warmboots;

    public static void register() {
        // 注册普通物品
        raw_beryllium = new Item().setUnlocalizedName("raw_beryllium").setTextureName("tempmisc:raw_beryllium").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(raw_beryllium, "raw_beryllium");

        temp = new Item().setUnlocalizedName("temp").setTextureName("tempmisc:temp").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(temp, "temp");

        waterIcon = new Item().setUnlocalizedName("waterIcon").setTextureName("tempmisc:water").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(waterIcon, "waterIcon");

        sanIcon = new Item().setUnlocalizedName("sanIcon").setTextureName("tempmisc:san").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(sanIcon, "sanIcon");

        lungIcon = new Item().setUnlocalizedName("lungIcon").setTextureName("tempmisc:air").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(lungIcon, "lungIcon");

        sleepIcon = new Item().setUnlocalizedName("sleepIcon").setTextureName("tempmisc:moon").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(sleepIcon, "sleepIcon");

        handIcon = new Item().setUnlocalizedName("handIcon").setTextureName("tempmisc:hand").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(handIcon, "handIcon");

        night = new Item().setUnlocalizedName("night").setTextureName("tempmisc:emo").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(night, "night");

        handIcon2 = new Item().setUnlocalizedName("handIcon2").setTextureName("tempmisc:hand2").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(handIcon2, "handIcon2");

        usedIcon = new Item().setUnlocalizedName("usedIcon").setTextureName("tempmisc:used").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(usedIcon, "usedIcon");

        whelemt = new Item().setUnlocalizedName("whelemt").setTextureName("tempmisc:whelemt").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(whelemt, "whelemt");

        // 带耐久的物品
        wplate = new ItemWplate().setUnlocalizedName("wplate").setTextureName("tempmisc:stringroll").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(wplate, "wplate");

        spindle_whorl = new ItemSpindleWhorl().setUnlocalizedName("spindle_whorl").setTextureName("tempmisc:string").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(spindle_whorl, "spindle_whorl");

        pige1 = new ItemPige1().setUnlocalizedName("pige1").setTextureName("tempmisc:pige1").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(pige1, "pige1");

        pige2 = new ItemPige2().setUnlocalizedName("pige2").setTextureName("tempmisc:pige2").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(pige2, "pige2");

        silt = new Item().setUnlocalizedName("silt").setTextureName("tempmisc:silt").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(silt, "silt");

        konjac_flour = new Item().setUnlocalizedName("konjac_flour").setTextureName("tempmisc:konjac").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(konjac_flour, "konjac_flour");

        rottenbottle = new Item().setUnlocalizedName("rottenbottle").setTextureName("tempmisc:rottenbottle").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(rottenbottle, "rottenbottle");

        rottenbucket = new Item().setUnlocalizedName("rottenbucket").setTextureName("tempmisc:rottenbucket").setCreativeTab(CreativeTabs.tabMisc);
        GameRegistry.registerItem(rottenbucket, "rottenbucket");

        // 食物
        ice_cream = new ItemFood(2, 0.3f, false).setAlwaysEdible().setUnlocalizedName("ice_cream").setTextureName("tempmisc:liqud_ice_cream").setCreativeTab(CreativeTabs.tabFood);
        GameRegistry.registerItem(ice_cream, "ice_cream");

        rottenwan = new ItemFood(2, 0.3f, false).setUnlocalizedName("rottenwan").setTextureName("tempmisc:rottenwan").setCreativeTab(CreativeTabs.tabFood);
        GameRegistry.registerItem(rottenwan, "rottenwan");

        konjac_strips = new ItemFood(3, 0.3f, false).setUnlocalizedName("konjac_strips").setTextureName("tempmisc:spicykonjacstrips").setCreativeTab(CreativeTabs.tabFood);
        GameRegistry.registerItem(konjac_strips, "konjac_strips");

        konjac_spicy_strips = new ItemFood(2, 0.3f, false).setUnlocalizedName("konjac_spicy_strips").setTextureName("tempmisc:konjacstrips").setCreativeTab(CreativeTabs.tabFood);
        GameRegistry.registerItem(konjac_spicy_strips, "konjac_spicy_strips");

        // 盔甲
        warmhelmet = new ItemWarmHelmet().setUnlocalizedName("warmhelmet").setTextureName("tempmisc:warmhelmet").setCreativeTab(CreativeTabs.tabCombat);
        GameRegistry.registerItem(warmhelmet, "warmhelmet");

        warmplate = new ItemWarmChestplate().setUnlocalizedName("warmplate").setTextureName("tempmisc:warmplate").setCreativeTab(CreativeTabs.tabCombat);
        GameRegistry.registerItem(warmplate, "warmplate");

        warmlegs = new ItemWarmLeggings().setUnlocalizedName("warmlegs").setTextureName("tempmisc:warmlegs").setCreativeTab(CreativeTabs.tabCombat);
        GameRegistry.registerItem(warmlegs, "warmlegs");

        warmboots = new ItemWarmBoots().setUnlocalizedName("warmboots").setTextureName("tempmisc:warmboots").setCreativeTab(CreativeTabs.tabCombat);
        GameRegistry.registerItem(warmboots, "warmboots");
    }
}
