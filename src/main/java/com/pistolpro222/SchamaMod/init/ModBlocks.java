package com.pistolpro222.SchamaMod.init;

import java.util.ArrayList;
import java.util.List;

import com.pistolpro222.SchamaMod.blocks.BlockBase;
import com.pistolpro222.SchamaMod.blocks.CopperBlock;
import com.pistolpro222.SchamaMod.blocks.CopperOre;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class ModBlocks {
	public static final List<Block> BLOCKS = new ArrayList<Block>();
	
	public static final Block COPPER_BLOCK = new CopperBlock("copper_block", Material.IRON);
	
	public static final Block COPPER_ORE = new CopperOre("copper_ore", Material.ROCK);
}
