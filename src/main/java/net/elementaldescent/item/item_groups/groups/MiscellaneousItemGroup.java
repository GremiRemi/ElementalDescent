package net.elementaldescent.item.item_groups.groups;

import net.elementaldescent.ElementalDescent;
import net.elementaldescent.block.custom.MountEggBlocks;
import net.elementaldescent.item.custom_items.CustomWeapons;
import net.elementaldescent.item.custom_items.EndItems;
import net.elementaldescent.item.custom_items.ShieldItems;
import net.elementaldescent.item.custom_items.SilverItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class MiscellaneousItemGroup {
    public static final ResourceKey<CreativeModeTab> MISCELLANEOUS_ITEM_GROUP_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "miscellaneous_item_group"));
    public static final CreativeModeTab MISCELLANEOUS_ITEM_GROUP = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(EndItems.ENDERITE_INGOT))
            .title(Component.translatable("itemgroup.miscellaneous_item_group"))
            .displayItems((parameters, output) -> {
                output.accept(MountEggBlocks.PEGASUS_EGG);
                output.accept(MountEggBlocks.PHOENIX_EGG);
                output.accept(MountEggBlocks.VOID_EGG);
                output.accept(net.elementaldescent.warp.WarpBlocks.WARP_GATE);

                output.accept(CustomWeapons.HEAVY_TIP);
                output.accept(CustomWeapons.SPEAR);

                output.accept(CustomWeapons.LEATHER_GLOVES);
                output.accept(CustomWeapons.CHAIN_GLOVES);

                output.accept(CustomWeapons.COPPER_BATTLEAXE);
                output.accept(CustomWeapons.COPPER_DAGGERS);
                output.accept(CustomWeapons.COPPER_BATTLE_HAMMER);
                output.accept(CustomWeapons.COPPER_LONGSWORD);
                output.accept(CustomWeapons.COPPER_SCYTHE);
                output.accept(CustomWeapons.COPPER_PIKE);
                output.accept(CustomWeapons.COPPER_GLOVES);
                output.accept(ShieldItems.COPPER_SHIELD);

                output.accept(CustomWeapons.GOLD_BATTLEAXE);
                output.accept(CustomWeapons.GOLD_DAGGERS);
                output.accept(CustomWeapons.GOLD_BATTLE_HAMMER);
                output.accept(CustomWeapons.GOLD_LONGSWORD);
                output.accept(CustomWeapons.GOLD_SCYTHE);
                output.accept(CustomWeapons.GOLD_PIKE);
                output.accept(CustomWeapons.GOLD_GLOVES);
                output.accept(ShieldItems.GOLD_SHIELD);

                output.accept(CustomWeapons.IRON_BATTLEAXE);
                output.accept(CustomWeapons.IRON_DAGGERS);
                output.accept(CustomWeapons.IRON_BATTLE_HAMMER);
                output.accept(CustomWeapons.IRON_LONGSWORD);
                output.accept(CustomWeapons.IRON_SCYTHE);
                output.accept(CustomWeapons.IRON_PIKE);
                output.accept(CustomWeapons.IRON_GLOVES);

                output.accept(CustomWeapons.SILVER_BATTLEAXE);
                output.accept(CustomWeapons.SILVER_DAGGERS);
                output.accept(CustomWeapons.SILVER_BATTLE_HAMMER);
                output.accept(CustomWeapons.SILVER_LONGSWORD);
                output.accept(CustomWeapons.SILVER_SCYTHE);
                output.accept(CustomWeapons.SILVER_PIKE);
                output.accept(CustomWeapons.SILVER_GLOVES);
                output.accept(ShieldItems.SILVER_SHIELD);

                output.accept(CustomWeapons.PLATINUM_BATTLEAXE);
                output.accept(CustomWeapons.PLATINUM_DAGGERS);
                output.accept(CustomWeapons.PLATINUM_BATTLE_HAMMER);
                output.accept(CustomWeapons.PLATINUM_LONGSWORD);
                output.accept(CustomWeapons.PLATINUM_SCYTHE);
                output.accept(CustomWeapons.PLATINUM_PIKE);
                output.accept(CustomWeapons.PLATINUM_GLOVES);
                output.accept(ShieldItems.PLATINUM_SHIELD);

                output.accept(CustomWeapons.DIAMOND_BATTLEAXE);
                output.accept(CustomWeapons.DIAMOND_DAGGERS);
                output.accept(CustomWeapons.DIAMOND_BATTLE_HAMMER);
                output.accept(CustomWeapons.DIAMOND_LONGSWORD);
                output.accept(CustomWeapons.DIAMOND_SCYTHE);
                output.accept(CustomWeapons.DIAMOND_PIKE);
                output.accept(CustomWeapons.DIAMOND_GLOVES);
                output.accept(ShieldItems.DIAMOND_SHIELD);

                output.accept(CustomWeapons.COBALT_GLOVES);
                output.accept(CustomWeapons.MANGANESE_GLOVES);

                output.accept(CustomWeapons.TITANIUM_BATTLEAXE);
                output.accept(CustomWeapons.TITANIUM_DAGGERS);
                output.accept(CustomWeapons.TITANIUM_BATTLE_HAMMER);
                output.accept(CustomWeapons.TITANIUM_LONGSWORD);
                output.accept(CustomWeapons.TITANIUM_SCYTHE);
                output.accept(CustomWeapons.TITANIUM_PIKE);
                output.accept(CustomWeapons.TITANIUM_GLOVES);
                output.accept(ShieldItems.TITANIUM_SHIELD);

                output.accept(CustomWeapons.NETHERITE_BATTLEAXE);
                output.accept(CustomWeapons.NETHERITE_DAGGERS);
                output.accept(CustomWeapons.NETHERITE_BATTLE_HAMMER);
                output.accept(CustomWeapons.NETHERITE_LONGSWORD);
                output.accept(CustomWeapons.NETHERITE_SCYTHE);
                output.accept(CustomWeapons.NETHERITE_PIKE);
                output.accept(CustomWeapons.NETHERITE_GLOVES);
                output.accept(ShieldItems.NETHERITE_SHIELD);

                output.accept(CustomWeapons.TUNGSTEN_BATTLEAXE);
                output.accept(CustomWeapons.TUNGSTEN_DAGGERS);
                output.accept(CustomWeapons.TUNGSTEN_BATTLE_HAMMER);
                output.accept(CustomWeapons.TUNGSTEN_LONGSWORD);
                output.accept(CustomWeapons.TUNGSTEN_SCYTHE);
                output.accept(CustomWeapons.TUNGSTEN_PIKE);
                output.accept(CustomWeapons.TUNGSTEN_GLOVES);
                output.accept(ShieldItems.TUNGSTEN_SHIELD);

                output.accept(CustomWeapons.ENDERITE_BATTLEAXE);
                output.accept(CustomWeapons.ENDERITE_DAGGERS);
                output.accept(CustomWeapons.ENDERITE_BATTLE_HAMMER);
                output.accept(CustomWeapons.ENDERITE_LONGSWORD);
                output.accept(CustomWeapons.ENDERITE_SCYTHE);
                output.accept(CustomWeapons.ENDERITE_PIKE);
                output.accept(CustomWeapons.ENDERITE_GLOVES);
                output.accept(ShieldItems.ENDERITE_SHIELD);

                output.accept(CustomWeapons.HELIOS_KATANA);
                output.accept(CustomWeapons.HYPERION_KATANA);
            }).build();

    public static void registerItemGroup() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, MISCELLANEOUS_ITEM_GROUP_KEY, MISCELLANEOUS_ITEM_GROUP);
    }
}
