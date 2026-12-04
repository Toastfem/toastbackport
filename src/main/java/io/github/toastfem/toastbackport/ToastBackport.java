package io.github.toastfem.toastbackport;

import io.github.toastfem.toastbackport.block.SmoothStone;
import io.github.toastfem.toastbackport.item.RottenFlesh;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.modificationstation.stationapi.api.event.registry.BlockRegistryEvent;
import net.modificationstation.stationapi.api.event.registry.ItemRegistryEvent;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.template.block.TemplateBlock;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;
import org.apache.logging.log4j.Logger;

public class ToastBackport {
    @Entrypoint.Namespace
    public static Namespace NAMESPACE;

    @Entrypoint.Logger
    public static Logger LOGGER = Null.get();

    // Blocks
    public static Block smoothStone;

    // Items
    public static Item rottenFlesh;

    @EventListener
    public void registerBlocks(BlockRegistryEvent event) {
        smoothStone = new SmoothStone(NAMESPACE.id("smooth_stone")).setTranslationKey(NAMESPACE, "smooth_stone");
    }

    @EventListener
    public void registerItems(ItemRegistryEvent event) {
        rottenFlesh = new RottenFlesh(NAMESPACE.id("rotten_flesh")).setTranslationKey(NAMESPACE, "rotten_flesh");
    }
}
