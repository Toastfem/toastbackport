package io.github.toastfem.toastbackport.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.template.item.TemplateItem;
import net.modificationstation.stationapi.api.util.Identifier;

public class RottenFlesh extends TemplateItem {
    public RottenFlesh(Identifier identifier) {
        super(identifier);
        this.setMaxCount(64);
    }

    @Override
    public ItemStack use(ItemStack stack, World world, PlayerEntity user) {
        stack.count--;

        if(world.random.nextFloat() < 0.80F) {
            user.damage(null, 1);
        } else {
            user.heal(2);
        }

        return stack;
    }
}
