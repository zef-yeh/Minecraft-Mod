package com.pistolpro222.SchamaMod.init;

import java.util.ArrayList;
import java.util.List;

import com.pistolpro222.SchamaMod.items.ItemBase;
import com.pistolpro222.SchamaMod.items.armor.ArmorBase;
import com.pistolpro222.SchamaMod.items.food.FoodBase;
import com.pistolpro222.SchamaMod.items.food.FoodEffectBase;
import com.pistolpro222.SchamaMod.items.tools.ToolAxe;
import com.pistolpro222.SchamaMod.items.tools.ToolHoe;
import com.pistolpro222.SchamaMod.items.tools.ToolPickaxe;
import com.pistolpro222.SchamaMod.items.tools.ToolSpade;
import com.pistolpro222.SchamaMod.items.tools.ToolSword;
import com.pistolpro222.SchamaMod.util.Reference;

import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemSword;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.common.util.EnumHelper;

public class ModItems {
	
	// materials
	public static final ToolMaterial MATERIAL_COPPER_INGOT = EnumHelper.addToolMaterial("material_copper_ingot", 2, 131, 6.0F, 1.0F, 14);
	public static final ToolMaterial MATERIAL_END_INGOT = EnumHelper.addToolMaterial("material_end_ingot", 3, 3000, 12.0F, 6.0F, 30);
	
	// armor material
	public static final ArmorMaterial ARMOR_MATERIAL_COPPER_INGOT = EnumHelper.addArmorMaterial("armor_material_copper_ingot", Reference.MOD_ID+ ":copper_ingot", 10, 
			new int[] {1, 3, 4, 1}, 10, SoundEvents.ITEM_ARMOR_EQUIP_IRON, 0.0F);
	
	public static final ArmorMaterial ARMOR_MATERIAL_END_INGOT = EnumHelper.addArmorMaterial("armor_material_end_ingot", Reference.MOD_ID+ ":end_ingot", 10, 
			new int[] {5, 8, 10, 5}, 10, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, 0.0F);
	
	
	// items add em here
	public static final List<Item> ITEMS = new ArrayList<Item>();
	
	public static final Item COPPER_INGOT = new ItemBase("copper_ingot");
	public static final Item END_INGOT = new ItemBase("end_ingot");
	
	// TOOLS
	public static final ItemSword COPPER_SWORD = new ToolSword("copper_sword", MATERIAL_COPPER_INGOT);
	
	public static final ItemSpade COPPER_SHOVEL = new ToolSpade("copper_shovel", MATERIAL_COPPER_INGOT);
	
	public static final ItemPickaxe COPPER_PICKAXE = new ToolPickaxe("copper_pickaxe", MATERIAL_COPPER_INGOT);
	
	public static final ItemAxe COPPER_AXE = new ToolAxe("copper_axe", MATERIAL_COPPER_INGOT);
	
	public static final ItemHoe COPPER_HOE = new ToolHoe("copper_hoe", MATERIAL_COPPER_INGOT);
	
	public static final ItemSword END_SWORD = new ToolSword("end_sword", MATERIAL_END_INGOT);
	
	public static final ItemSpade END_SHOVEL = new ToolSpade("end_shovel", MATERIAL_END_INGOT);
	
	public static final ItemPickaxe END_PICKAXE = new ToolPickaxe("end_pickaxe", MATERIAL_END_INGOT);
	
	public static final ItemAxe END_AXE = new ToolAxe("end_axe", MATERIAL_END_INGOT);
	
	public static final ItemHoe END_HOE = new ToolHoe("end_hoe", MATERIAL_END_INGOT);
	
	
	// ARMOR
	
	public static final Item COPPER_HELMET = new ArmorBase("copper_helmet", ARMOR_MATERIAL_COPPER_INGOT, 1, EntityEquipmentSlot.HEAD);
	public static final Item COPPER_CHESTPLATE = new ArmorBase("copper_chestplate", ARMOR_MATERIAL_COPPER_INGOT, 1, EntityEquipmentSlot.CHEST);
	public static final Item COPPER_LEGGINGS = new ArmorBase("copper_leggings", ARMOR_MATERIAL_COPPER_INGOT, 2, EntityEquipmentSlot.LEGS);
	public static final Item COPPER_BOOTS = new ArmorBase("copper_boots", ARMOR_MATERIAL_COPPER_INGOT, 1, EntityEquipmentSlot.FEET);
	
	
	public static final Item END_HELMET = new ArmorBase("end_helmet", ARMOR_MATERIAL_END_INGOT, 1, EntityEquipmentSlot.HEAD);
	public static final Item END_CHESTPLATE = new ArmorBase("end_chestplate", ARMOR_MATERIAL_END_INGOT, 1, EntityEquipmentSlot.CHEST);
	public static final Item END_LEGGINGS = new ArmorBase("end_leggings", ARMOR_MATERIAL_END_INGOT, 2, EntityEquipmentSlot.LEGS);
	public static final Item END_BOOTS = new ArmorBase("end_boots", ARMOR_MATERIAL_END_INGOT, 1, EntityEquipmentSlot.FEET);
	
	// food
	public static final Item TOAST = new FoodBase("toast", 5, 12.0f, false);
	public static final Item BREAD_SLICE = new FoodBase("bread_slice", 2, 2.5f, false);
	public static final Item BURNT_TOAST = new FoodEffectBase("burnt_toast", 0, 0.1f, false, new PotionEffect(MobEffects.WITHER, (60*20), 255, false, true));
	
}
