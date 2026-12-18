package net.elementaldescent.tags;

import net.elementaldescent.ElementalDescent;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ElementalDescentTags {
    public static class Blocks {
        public static final TagKey<Block> needsEnderiteTool = createTag("needs_enderite_tool");
        public static final TagKey<Block> incorrectForEnderiteTool = createTag("incorrect_enderite_tool");


        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> SILVER_TOOL_MATERIALS = createTag("repairs_silver");
        public static final TagKey<Item> PLATINUM_TOOL_MATERIALS = createTag("enderite_tool_materials");
        public static final TagKey<Item> TITANIUM_TOOL_MATERIALS = createTag("enderite_tool_materials");
        public static final TagKey<Item> COBALT_TOOL_MATERIALS = createTag("cobalt_tool_materials");
        public static final TagKey<Item> MANGANESE_TOOL_MATERIALS = createTag("manganese_tool_materials");
        public static final TagKey<Item> TUNGSTEN_TOOL_MATERIALS = createTag("enderite_tool_materials");
        public static final TagKey<Item> ENDERITE_TOOL_MATERIALS = createTag("enderite_tool_materials");


        public static final TagKey<Item> repairsRuby = createTag("repairs_ruby");
        public static final TagKey<Item> repairsEmerald = createTag("repairs_emerald");
        public static final TagKey<Item> repairsTopaz = createTag("repairs_topaz");
        public static final TagKey<Item> repairsAmethyst =  createTag("repairs_amethyst");
        public static final TagKey<Item> repairsSapphire = createTag("repairs_sapphire");
        public static final TagKey<Item> repairsAetherite = createTag("repairs_aetherite");
        public static final TagKey<Item> repairsVoidite = createTag("repairs_void");

        public static final TagKey<Item> HELIOS_REPAIR_MATERIAL = createTag("helios_repair_material");
        public static final TagKey<Item> HYPERION_REPAIR_MATERIAL = createTag("hyperion_repair_material");

        private static TagKey<Item> createTag(String name) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, name));
        }
    }
}
