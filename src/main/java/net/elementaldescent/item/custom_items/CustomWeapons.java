package net.elementaldescent.item.custom_items;

import net.elementaldescent.item.item_classes.glove_item.GloveItem;
import net.elementaldescent.item.tool_materials.EnderiteToolKey;
import net.elementaldescent.tags.ElementalDescentTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import static net.elementaldescent.item.ElementalDescentItems.registerItem;
import static net.elementaldescent.item.item_classes.weapons.WeaponHelper.registerWeapon;

public class CustomWeapons {
    public static final Item ECHO_ROD = registerItem("echo_rod", Item::new);
    public static final Item HEAVY_TIP = registerItem("heavy_tip", Item::new);
    public static final Item SPEAR = registerItem("spear", properties -> new Item(properties.spear(EnderiteToolKey.ENDERITE_TOOL_MATERIAL, 1,1,1,1,1,1,1,1,1)));

    public static final Item LEATHER_GLOVES = registerItem("leather_gloves", props -> new GloveItem(props, 1.0, 55));
    public static final Item CHAIN_GLOVES = registerItem("chain_gloves", props -> new GloveItem(props, 1.0, 165));
    public static final Item COPPER_GLOVES = registerItem("copper_gloves", props -> new GloveItem(props, 1.0, 121));
    public static final Item IRON_GLOVES = registerItem("iron_gloves", props -> new GloveItem(props, 3.0, 165));
    public static final Item GOLD_GLOVES = registerItem("gold_gloves", props -> new GloveItem(props, 1.0, 77));
    public static final Item SILVER_GLOVES = registerItem("silver_gloves", props -> new GloveItem(props, 2.0, 20));
    public static final Item PLATINUM_GLOVES = registerItem("platinum_gloves", props -> new GloveItem(props, 2.0, 200));
    public static final Item COBALT_GLOVES = registerItem("cobalt_gloves", props -> new GloveItem(props, 2.0, 200));
    public static final Item MANGANESE_GLOVES = registerItem("manganese_gloves", props -> new GloveItem(props, 2.0, 200));
    public static final Item TITANIUM_GLOVES = registerItem("titanium_gloves", props -> new GloveItem(props, 2.0, 250));
    public static final Item TUNGSTEN_GLOVES = registerItem("tungsten_gloves", props -> new GloveItem(props, 2.0, 300));
    public static final Item DIAMOND_GLOVES = registerItem("diamond_gloves", props -> new GloveItem(props, 3.0, 363));
    public static final Item NETHERITE_GLOVES = registerItem("netherite_gloves", props -> new GloveItem(props, 3.0, 407));
    public static final Item ENDERITE_GLOVES = registerItem("enderite_gloves", props -> new GloveItem(props, 4.0, 508));

    public static final Item COPPER_DAGGERS = weapon(WeaponTier.COPPER, WeaponType.DAGGER);
    public static final Item COPPER_LONGSWORD = weapon(WeaponTier.COPPER, WeaponType.LONGSWORD);
    public static final Item COPPER_BATTLEAXE = weapon(WeaponTier.COPPER, WeaponType.BATTLEAXE);
    public static final Item COPPER_BATTLE_HAMMER = weapon(WeaponTier.COPPER, WeaponType.BATTLE_HAMMER);
    public static final Item COPPER_SCYTHE = weapon(WeaponTier.COPPER, WeaponType.SCYTHE);
    public static final Item COPPER_PIKE = weapon(WeaponTier.COPPER, WeaponType.PIKE);

    public static final Item IRON_DAGGERS = weapon(WeaponTier.IRON, WeaponType.DAGGER);
    public static final Item IRON_LONGSWORD = weapon(WeaponTier.IRON, WeaponType.LONGSWORD);
    public static final Item IRON_BATTLEAXE = weapon(WeaponTier.IRON, WeaponType.BATTLEAXE);
    public static final Item IRON_BATTLE_HAMMER = weapon(WeaponTier.IRON, WeaponType.BATTLE_HAMMER);
    public static final Item IRON_SCYTHE = weapon(WeaponTier.IRON, WeaponType.SCYTHE);
    public static final Item IRON_PIKE = weapon(WeaponTier.IRON, WeaponType.PIKE);

    public static final Item GOLD_DAGGERS = weapon(WeaponTier.GOLD, WeaponType.DAGGER);
    public static final Item GOLD_LONGSWORD = weapon(WeaponTier.GOLD, WeaponType.LONGSWORD);
    public static final Item GOLD_BATTLEAXE = weapon(WeaponTier.GOLD, WeaponType.BATTLEAXE);
    public static final Item GOLD_BATTLE_HAMMER = weapon(WeaponTier.GOLD, WeaponType.BATTLE_HAMMER);
    public static final Item GOLD_SCYTHE = weapon(WeaponTier.GOLD, WeaponType.SCYTHE);
    public static final Item GOLD_PIKE = weapon(WeaponTier.GOLD, WeaponType.PIKE);

    public static final Item SILVER_DAGGERS = weapon(WeaponTier.SILVER, WeaponType.DAGGER);
    public static final Item SILVER_LONGSWORD = weapon(WeaponTier.SILVER, WeaponType.LONGSWORD);
    public static final Item SILVER_BATTLEAXE = weapon(WeaponTier.SILVER, WeaponType.BATTLEAXE);
    public static final Item SILVER_BATTLE_HAMMER = weapon(WeaponTier.SILVER, WeaponType.BATTLE_HAMMER);
    public static final Item SILVER_SCYTHE = weapon(WeaponTier.SILVER, WeaponType.SCYTHE);
    public static final Item SILVER_PIKE = weapon(WeaponTier.SILVER, WeaponType.PIKE);

    public static final Item PLATINUM_DAGGERS = weapon(WeaponTier.PLATINUM, WeaponType.DAGGER);
    public static final Item PLATINUM_LONGSWORD = weapon(WeaponTier.PLATINUM, WeaponType.LONGSWORD);
    public static final Item PLATINUM_BATTLEAXE = weapon(WeaponTier.PLATINUM, WeaponType.BATTLEAXE);
    public static final Item PLATINUM_BATTLE_HAMMER = weapon(WeaponTier.PLATINUM, WeaponType.BATTLE_HAMMER);
    public static final Item PLATINUM_SCYTHE = weapon(WeaponTier.PLATINUM, WeaponType.SCYTHE);
    public static final Item PLATINUM_PIKE = weapon(WeaponTier.PLATINUM, WeaponType.PIKE);

    public static final Item TITANIUM_DAGGERS = weapon(WeaponTier.TITANIUM, WeaponType.DAGGER);
    public static final Item TITANIUM_LONGSWORD = weapon(WeaponTier.TITANIUM, WeaponType.LONGSWORD);
    public static final Item TITANIUM_BATTLEAXE = weapon(WeaponTier.TITANIUM, WeaponType.BATTLEAXE);
    public static final Item TITANIUM_BATTLE_HAMMER = weapon(WeaponTier.TITANIUM, WeaponType.BATTLE_HAMMER);
    public static final Item TITANIUM_SCYTHE = weapon(WeaponTier.TITANIUM, WeaponType.SCYTHE);
    public static final Item TITANIUM_PIKE = weapon(WeaponTier.TITANIUM, WeaponType.PIKE);

    public static final Item TUNGSTEN_DAGGERS = weapon(WeaponTier.TUNGSTEN, WeaponType.DAGGER);
    public static final Item TUNGSTEN_LONGSWORD = weapon(WeaponTier.TUNGSTEN, WeaponType.LONGSWORD);
    public static final Item TUNGSTEN_BATTLEAXE = weapon(WeaponTier.TUNGSTEN, WeaponType.BATTLEAXE);
    public static final Item TUNGSTEN_BATTLE_HAMMER = weapon(WeaponTier.TUNGSTEN, WeaponType.BATTLE_HAMMER);
    public static final Item TUNGSTEN_SCYTHE = weapon(WeaponTier.TUNGSTEN, WeaponType.SCYTHE);
    public static final Item TUNGSTEN_PIKE = weapon(WeaponTier.TUNGSTEN, WeaponType.PIKE);

    public static final Item DIAMOND_DAGGERS = weapon(WeaponTier.DIAMOND, WeaponType.DAGGER);
    public static final Item DIAMOND_LONGSWORD = weapon(WeaponTier.DIAMOND, WeaponType.LONGSWORD);
    public static final Item DIAMOND_BATTLEAXE = weapon(WeaponTier.DIAMOND, WeaponType.BATTLEAXE);
    public static final Item DIAMOND_BATTLE_HAMMER = weapon(WeaponTier.DIAMOND, WeaponType.BATTLE_HAMMER);
    public static final Item DIAMOND_SCYTHE = weapon(WeaponTier.DIAMOND, WeaponType.SCYTHE);
    public static final Item DIAMOND_PIKE = weapon(WeaponTier.DIAMOND, WeaponType.PIKE);

    public static final Item NETHERITE_DAGGERS = weapon(WeaponTier.NETHERITE, WeaponType.DAGGER);
    public static final Item NETHERITE_LONGSWORD = weapon(WeaponTier.NETHERITE, WeaponType.LONGSWORD);
    public static final Item NETHERITE_BATTLEAXE = weapon(WeaponTier.NETHERITE, WeaponType.BATTLEAXE);
    public static final Item NETHERITE_BATTLE_HAMMER = weapon(WeaponTier.NETHERITE, WeaponType.BATTLE_HAMMER);
    public static final Item NETHERITE_SCYTHE = weapon(WeaponTier.NETHERITE, WeaponType.SCYTHE);
    public static final Item NETHERITE_PIKE = weapon(WeaponTier.NETHERITE, WeaponType.PIKE);

    public static final Item ENDERITE_DAGGERS = weapon(WeaponTier.ENDERITE, WeaponType.DAGGER);
    public static final Item ENDERITE_LONGSWORD = weapon(WeaponTier.ENDERITE, WeaponType.LONGSWORD);
    public static final Item ENDERITE_BATTLEAXE = weapon(WeaponTier.ENDERITE, WeaponType.BATTLEAXE);
    public static final Item ENDERITE_BATTLE_HAMMER = weapon(WeaponTier.ENDERITE, WeaponType.BATTLE_HAMMER);
    public static final Item ENDERITE_SCYTHE = weapon(WeaponTier.ENDERITE, WeaponType.SCYTHE);
    public static final Item ENDERITE_PIKE = weapon(WeaponTier.ENDERITE, WeaponType.PIKE);

    public enum WeaponType {
        DAGGER        ("daggers",       2.0f, 2.4f, 0.00f,  0.8f),
        LONGSWORD     ("longsword",     4.0f, 1.6f, 0.50f,  1.0f),
        BATTLEAXE     ("battleaxe",     6.0f, 1.0f, 0.50f,  1.2f),
        BATTLE_HAMMER ("battle_hammer", 7.0f, 0.8f, 0.75f, 1.4f),
        SCYTHE        ("scythe",        4.5f, 1.3f, 1.00f,  1.0f),
        PIKE          ("pike",          5.0f, 0.7f, 1.5f, 1.0f);

        public final String suffix;
        public final float damage, speed, reach, durabilityMult;
        WeaponType(String suffix, float damage, float speed, float reach, float durabilityMult) {
            this.suffix = suffix; this.damage = damage; this.speed = speed;
            this.reach = reach; this.durabilityMult = durabilityMult;
        }
    }

    public enum WeaponTier {
        COPPER    ("copper",    1.5f, 190,  ItemTags.COPPER_TOOL_MATERIALS),
        IRON      ("iron",      2.0f, 250,  ItemTags.IRON_TOOL_MATERIALS),
        GOLD      ("gold",      0.0f, 32,   ItemTags.GOLD_TOOL_MATERIALS),
        SILVER    ("silver",    2.5f, 400,  ElementalDescentTags.Items.SILVER_TOOL_MATERIALS),
        PLATINUM  ("platinum",  2.5f, 400,  ElementalDescentTags.Items.PLATINUM_TOOL_MATERIALS),
        COBALT    ("cobalt",    2.5f, 400,  ElementalDescentTags.Items.COBALT_TOOL_MATERIALS),
        MANGANESE ("manganese", 2.5f, 400,  ElementalDescentTags.Items.MANGANESE_TOOL_MATERIALS),
        TITANIUM  ("titanium",  2.5f, 400,  ElementalDescentTags.Items.TITANIUM_TOOL_MATERIALS),
        TUNGSTEN  ("tungsten",  2.5f, 400,  ElementalDescentTags.Items.TUNGSTEN_TOOL_MATERIALS),
        DIAMOND   ("diamond",   3.0f, 1561, ItemTags.DIAMOND_TOOL_MATERIALS),
        NETHERITE ("netherite", 4.0f, 2031, ItemTags.NETHERITE_TOOL_MATERIALS),
        ENDERITE  ("enderite",  2.5f, 400,  ElementalDescentTags.Items.ENDERITE_TOOL_MATERIALS);

        public final String id;
        public final float damageBonus;
        public final int durability;
        public final TagKey<Item> repairTag;
        WeaponTier(String id, float damageBonus, int durability, TagKey<Item> repairTag) {
            this.id = id; this.damageBonus = damageBonus; this.durability = durability; this.repairTag = repairTag;
        }
    }

    public static Item weapon(WeaponTier tier, WeaponType type) {
        return registerWeapon(tier.id + "_" + type.suffix,
                type.damage + tier.damageBonus,
                type.speed,
                type.reach,
                Math.round(tier.durability * type.durabilityMult),
                tier.repairTag);
    }

    public static final Item HELIOS_KATANA = registerWeapon(  "helios_katana",   5.0f, 1.0f, 0.0f, 1000, ElementalDescentTags.Items.HELIOS_REPAIR_MATERIAL);
    public static final Item HYPERION_KATANA = registerWeapon("hyperion_katana", 5.0f, 1.0f, 0.0f, 1000, ElementalDescentTags.Items.HYPERION_REPAIR_MATERIAL);

    public static void registerItems() {}
}
