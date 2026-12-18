package net.elementaldescent.item.item_groups.groups;

import net.elementaldescent.ElementalDescent;
import net.elementaldescent.block.custom.FirBlocks;
import net.elementaldescent.block.custom.RedwoodBlocks;
import net.elementaldescent.item.custom_items.EndItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class OverworldItemGroup {
    public static final ResourceKey<CreativeModeTab> OVERWORLD_ITEM_GROUP_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "overworld_item_group"));
    public static final CreativeModeTab OVERWORLD_ITEM_GROUP = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(RedwoodBlocks.REDWOOD_PLANKS))
            .title(Component.translatable("itemgroup.overworld_item_group"))
            .displayItems((parameters, output) -> {
                output.accept(RedwoodBlocks.REDWOOD_LOG);
                output.accept(RedwoodBlocks.REDWOOD_WOOD);
                output.accept(RedwoodBlocks.STRIPPED_REDWOOD_LOG);
                output.accept(RedwoodBlocks.STRIPPED_REDWOOD_WOOD);
                output.accept(RedwoodBlocks.REDWOOD_PLANKS);
                output.accept(RedwoodBlocks.REDWOOD_STAIRS);
                output.accept(RedwoodBlocks.REDWOOD_SLAB);
                output.accept(RedwoodBlocks.REDWOOD_FENCE);
                output.accept(RedwoodBlocks.REDWOOD_FENCE_GATE);
                output.accept(RedwoodBlocks.REDWOOD_DOOR);
                output.accept(RedwoodBlocks.REDWOOD_TRAPDOOR);
                output.accept(RedwoodBlocks.REDWOOD_PRESSURE_PLATE);
                output.accept(RedwoodBlocks.REDWOOD_BUTTON);
                output.accept(RedwoodBlocks.REDWOOD_SHELF);
                output.accept(RedwoodBlocks.REDWOOD_SIGN);
                output.accept(RedwoodBlocks.REDWOOD_HANGING_SIGN);

                output.accept(FirBlocks.FIR_LOG);
                output.accept(FirBlocks.FIR_WOOD);
                output.accept(FirBlocks.STRIPPED_FIR_LOG);
                output.accept(FirBlocks.STRIPPED_FIR_WOOD);
                output.accept(FirBlocks.FIR_PLANKS);
                output.accept(FirBlocks.FIR_STAIRS);
                output.accept(FirBlocks.FIR_SLAB);
                output.accept(FirBlocks.FIR_FENCE);
                output.accept(FirBlocks.FIR_FENCE_GATE);
                output.accept(FirBlocks.FIR_DOOR);
                output.accept(FirBlocks.FIR_TRAPDOOR);
                output.accept(FirBlocks.FIR_PRESSURE_PLATE);
                output.accept(FirBlocks.FIR_BUTTON);
                output.accept(FirBlocks.FIR_SHELF);
                output.accept(FirBlocks.FIR_SIGN);
                output.accept(FirBlocks.FIR_HANGING_SIGN);
            }).build();

    public static void registerItemGroup() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, OVERWORLD_ITEM_GROUP_KEY, OVERWORLD_ITEM_GROUP);
    }
}
