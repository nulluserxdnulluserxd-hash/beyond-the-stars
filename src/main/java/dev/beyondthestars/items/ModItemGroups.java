package dev.beyondthestars.items;

import dev.beyondthestars.BeyondTheStarsMod;
import dev.beyondthestars.blocks.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;

public final class ModItemGroups {
    public static ItemGroup SPACE_GROUP;

    public static void register() {
        SPACE_GROUP = Registry.register(
                Registries.ITEM_GROUP,
                BeyondTheStarsMod.id("main"),
                FabricItemGroup.builder()
                        .displayName(Text.translatable("itemGroup.beyondthestars.main"))
                        .icon(() -> new ItemStack(ModItems.ROCKET_TIER_1))
                        .entries((context, entries) -> {
                            for (Item item : ModItems.ALL_ITEMS) {
                                entries.add(item);
                            }
                            for (Block block : ModBlocks.ALL_BLOCKS) {
                                entries.add(block);
                            }
                        })
                        .build()
        );
    }
}
