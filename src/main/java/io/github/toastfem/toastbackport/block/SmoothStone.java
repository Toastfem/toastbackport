package io.github.toastfem.toastbackport.block;

import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.template.block.TemplateBlock;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.Random;

public class SmoothStone extends TemplateBlock {
    public SmoothStone(Identifier identifier) {
        super(identifier, Material.STONE);
        this.setHardness(1.5F);
        this.setResistance(10.0F);
        this.setSoundGroup(TemplateBlock.STONE_SOUND_GROUP);
    }

    @Override
    public int getDroppedItemCount(Random random) {
        return 1;
    }

    @Override
    public int getTexture(int side, int meta) {
        return 6;
    }
}