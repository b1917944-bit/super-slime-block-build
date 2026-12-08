package dev.dlrkor.superslime;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class SuperSlimeMod implements ModInitializer {
    public static final String MOD_ID = "super_slime_block";

    public static final Block SUPER_SLIME_BLOCK = new SuperSlimeBlock(
            AbstractBlock.Settings.copy(Blocks.SLIME_BLOCK)
    );

    @Override
    public void onInitialize() {
        Identifier id = Identifier.of(MOD_ID, "super_slime_block");
        Registry.register(Registries.BLOCK, id, SUPER_SLIME_BLOCK);
        Registry.register(
                Registries.ITEM,
                id,
                new BlockItem(SUPER_SLIME_BLOCK, new Item.Settings())
        );
    }
}
