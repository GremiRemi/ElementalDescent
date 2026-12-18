package net.elementaldescent.item.item_groups.groups;

import net.elementaldescent.ElementalDescent;
import net.elementaldescent.block.custom.EchoBlocks;
import net.elementaldescent.item.custom_items.EndItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class AbyssItemGroup {
    public static final ResourceKey<CreativeModeTab> ABYSS_ITEM_GROUP_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "abyss_item_group"));
    public static final CreativeModeTab ABYSS_ITEM_GROUP = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(EndItems.ENDERITE_INGOT))
            .title(Component.translatable("itemgroup.abyss_item_group"))
            .displayItems((parameters, output) -> {
                output.accept(EchoBlocks.ECHO_LOG);
                output.accept(EchoBlocks.ECHO_WOOD);
                output.accept(EchoBlocks.STRIPPED_ECHO_LOG);
                output.accept(EchoBlocks.STRIPPED_ECHO_WOOD);
                output.accept(EchoBlocks.ECHO_PLANKS);
                output.accept(EchoBlocks.ECHO_STAIRS);
                output.accept(EchoBlocks.ECHO_SLAB);
                output.accept(EchoBlocks.ECHO_FENCE);
                output.accept(EchoBlocks.ECHO_FENCE_GATE);
                output.accept(EchoBlocks.ECHO_DOOR);
                output.accept(EchoBlocks.ECHO_TRAPDOOR);
                output.accept(EchoBlocks.ECHO_PRESSURE_PLATE);
                output.accept(EchoBlocks.ECHO_BUTTON);
                output.accept(EchoBlocks.ECHO_SHELF);
                output.accept(EchoBlocks.ECHO_SIGN);
                output.accept(EchoBlocks.ECHO_HANGING_SIGN);

            }).build();

    public static void registerItemGroup() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ABYSS_ITEM_GROUP_KEY, ABYSS_ITEM_GROUP);
    }
}
