package net.china_haerbin.minecraft_earth_china_mod;

import net.china_haerbin.minecraft_earth_china_mod.items.ShunYiShenQi;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.client.ClientSpriteRegistryCallback;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Material;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import org.lwjgl.system.CallbackI;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.util.registry.*;

public class MinecraftEarthChinaMod implements ModInitializer {
	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.

	public static final Logger LOGGER = LoggerFactory.getLogger("modid");

	public static final String MOD_ID = "minecraft_earth_china_mod";

	//将燧石镐加入mc的工具栏
	public static final Item SUISHIGAO = new Item(new FabricItemSettings().group(ItemGroups.GONGJU));
	//将燧石斧加入mc的工具栏
	public static final Item SUISHIFU = new Item(new FabricItemSettings().group(ItemGroups.GONGJU));
	//将燧石剑加入mc的工具栏
	public static final Item SUISHIJIAN = new Item(new FabricItemSettings().group(ItemGroups.GONGJU));
	//将燧石铲加入mc的工具栏
	public static final Item SUISHICHAN = new Item(new FabricItemSettings().group(ItemGroups.GONGJU));
	//瞬移神器（测试）
	public static final Item SUNYISHENQI= new ShunYiShenQi(new FabricItemSettings().group(ItemGroups.GONGJU));

	//创建银矿(方块)
	public static final Block YINKUANG_BLOCK = new Block(FabricBlockSettings.of(Material.STONE).strength(3f,4f).sounds(BlockSoundGroup.STONE));
	//将银矿方块加入mc的工具栏
	public static final BlockItem YINKUANG_BLOCK_ITEM = new BlockItem(YINKUANG_BLOCK,new FabricItemSettings().group(ItemGroups.FANGKUAI));
	//of后面的空格是方块的质地，如发声。 strength后的括号里有硬度和爆炸抗性数值，前者为硬度，后者为爆炸抗性。sounds括号里的表示这个方块的声音

	//硫矿
	public static final Block LIUKUANG_BLOCK = new Block(FabricBlockSettings.of(Material.STONE).strength(2f,1f).sounds(BlockSoundGroup.STONE));
	public static final BlockItem LIUKUANG_BLOCK_ITEM = new BlockItem(LIUKUANG_BLOCK,new FabricItemSettings().group(ItemGroups.FANGKUAI));
	//硫粉
	public static final Item LIUFEN = new Item(new FabricItemSettings().group(ItemGroups.WUPIN));
	//银锭
	public static final Item YINDING = new Item(new FabricItemSettings().group(ItemGroups.WUPIN));


	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		//将燧石镐加入到mc的指令栏
		Registry.register(Registry.ITEM, new Identifier("minecraft_earth_china_mod","suishigao"), SUISHIGAO);
		//将燧石斧加入到mc的指令栏
		Registry.register(Registry.ITEM, new Identifier("minecraft_earth_china_mod","suishifu"),SUISHIFU);
		//将燧石剑加入到mc的指令栏
		Registry.register(Registry.ITEM, new Identifier("minecraft_earth_china_mod","suishijian"),SUISHIJIAN);
		//将燧石铲加入到mc的指令栏
		Registry.register(Registry.ITEM, new Identifier("minecraft_earth_china_mod","suishichan"),SUISHICHAN);
		//瞬移神器（测试)
		Registry.register(Registry.ITEM, new Identifier("minecraft_earth_china_mod","shunyishenqi"),SUNYISHENQI);

		//银矿
		Registry.register(Registry.BLOCK, new Identifier("minecraft_earth_china_mod","yin_kuang"),YINKUANG_BLOCK);
		//将银矿注册到mc指令栏
		Registry.register(Registry.ITEM, new Identifier(MOD_ID,"yin_kuang"),YINKUANG_BLOCK_ITEM);

		//硫矿石
		Registry.register(Registry.BLOCK, new Identifier(MOD_ID,"liu_kuang"),LIUKUANG_BLOCK);
		Registry.register(Registry.ITEM, new Identifier(MOD_ID,"liu_kuang"),LIUKUANG_BLOCK_ITEM);
		//硫粉
		Registry.register(Registry.ITEM, new Identifier("minecraft_earth_china_mod","liu_fen"),LIUFEN);
		//银锭
		Registry.register(Registry.ITEM, new Identifier("minecraft_earth_china_mod","yin_ding"),YINDING);


		LOGGER.info("Hello Fabric world!");
	}
}
