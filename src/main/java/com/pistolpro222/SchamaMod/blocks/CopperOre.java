package com.pistolpro222.SchamaMod.blocks;

import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

public class CopperOre extends BlockBase 
{

	public CopperOre(String name, Material material) 
	{
		super(name, material);
		
		setSoundType(SoundType.STONE);
		setHardness(3.0F);
		setResistance(30.0F);
		setHarvestLevel("pickaxe", 0);
		
		
		
	}
	
}
