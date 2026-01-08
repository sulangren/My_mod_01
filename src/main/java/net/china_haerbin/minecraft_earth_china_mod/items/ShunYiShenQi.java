package net.china_haerbin.minecraft_earth_china_mod.items;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionUtil;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class ShunYiShenQi extends Item {

    public ShunYiShenQi(Settings settings) {
        super(settings);
    }



    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if(!world.isClient){
            user.clearStatusEffects();
        }
        user.playSound(SoundEvents.ENTITY_ENDER_DRAGON_DEATH, 1.0F, 1.0F);
        return TypedActionResult.success(user.getStackInHand(hand));
    }
}
