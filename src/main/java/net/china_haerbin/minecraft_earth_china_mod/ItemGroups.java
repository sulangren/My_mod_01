package net.china_haerbin.minecraft_earth_china_mod;

import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.lwjgl.system.CallbackI;

public class ItemGroups {

    public static final ItemGroup GONGJU = FabricItemGroupBuilder.build(
            new Identifier(MinecraftEarthChinaMod.MOD_ID,"gongju"),//括号里mod_id后面的是你的分类名
            () -> new ItemStack(MinecraftEarthChinaMod.SUNYISHENQI)//括号里的你的分类图标所在地
    );
    public static final ItemGroup FANGKUAI = FabricItemGroupBuilder.build(
            new Identifier(MinecraftEarthChinaMod.MOD_ID,"fangkuai"),
            () -> new ItemStack(MinecraftEarthChinaMod.YINKUANG_BLOCK)
    );
    public static final ItemGroup WUPIN = FabricItemGroupBuilder.build(
            new Identifier(MinecraftEarthChinaMod.MOD_ID,"wupin"),
            () -> new ItemStack(MinecraftEarthChinaMod.YINDING)
    );
}
