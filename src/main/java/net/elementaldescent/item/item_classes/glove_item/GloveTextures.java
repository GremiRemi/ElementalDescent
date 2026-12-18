package net.elementaldescent.item.item_classes.glove_item;

import net.elementaldescent.ElementalDescent;
import net.elementaldescent.item.ElementalDescentItems;
import net.elementaldescent.item.custom_items.CustomWeapons;
import net.elementaldescent.item.custom_items.SilverItems;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.HashMap;
import java.util.Map;

public class GloveTextures {
    private static final Map<Item, Identifier> MAP = new HashMap<>();

    public static void init() {
        MAP.put(CustomWeapons.LEATHER_GLOVES,
                ElementalDescent.id("textures/entity/gloves/leather.png"));
        MAP.put(CustomWeapons.CHAIN_GLOVES,
                ElementalDescent.id("textures/entity/gloves/chainmail.png"));
        MAP.put(CustomWeapons.COPPER_GLOVES,
                ElementalDescent.id("textures/entity/gloves/copper.png"));
        MAP.put(CustomWeapons.GOLD_GLOVES,
                ElementalDescent.id("textures/entity/gloves/gold.png"));
        MAP.put(CustomWeapons.IRON_GLOVES,
                ElementalDescent.id("textures/entity/gloves/iron.png"));
        MAP.put(CustomWeapons.SILVER_GLOVES,
                ElementalDescent.id("textures/entity/gloves/silver.png"));
        MAP.put(CustomWeapons.PLATINUM_GLOVES,
                ElementalDescent.id("textures/entity/gloves/platinum.png"));
        MAP.put(CustomWeapons.COBALT_GLOVES,
                ElementalDescent.id("textures/entity/gloves/cobalt.png"));
        MAP.put(CustomWeapons.MANGANESE_GLOVES,
                ElementalDescent.id("textures/entity/gloves/manganese.png"));
        MAP.put(CustomWeapons.TITANIUM_GLOVES,
                ElementalDescent.id("textures/entity/gloves/titanium.png"));
        MAP.put(CustomWeapons.TUNGSTEN_GLOVES,
                ElementalDescent.id("textures/entity/gloves/tungsten.png"));
        MAP.put(CustomWeapons.DIAMOND_GLOVES,
                ElementalDescent.id("textures/entity/gloves/diamond.png"));
        MAP.put(CustomWeapons.NETHERITE_GLOVES,
                ElementalDescent.id("textures/entity/gloves/netherite.png"));
        MAP.put(CustomWeapons.ENDERITE_GLOVES,
                ElementalDescent.id("textures/entity/gloves/enderite.png"));
    }

    public static Identifier get(Item item) { return MAP.get(item); }
}