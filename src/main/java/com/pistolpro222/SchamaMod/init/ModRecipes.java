package com.pistolpro222.SchamaMod.init;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class ModRecipes 
{
	public static void init() {
		GameRegistry.addSmelting(ModBlocks.COPPER_ORE, new ItemStack(ModItems.COPPER_INGOT, 1), 1.5f);
		GameRegistry.addSmelting(ModItems.BREAD_SLICE, new ItemStack(ModItems.TOAST, 1), 1.5f);
		GameRegistry.addSmelting(ModItems.TOAST, new ItemStack(ModItems.BURNT_TOAST, 1), 1.5f);
	}
}
