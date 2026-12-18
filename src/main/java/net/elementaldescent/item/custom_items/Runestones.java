package net.elementaldescent.item.custom_items;

import net.minecraft.world.item.Item;

import static net.elementaldescent.item.ElementalDescentItems.registerItem;

public class Runestones {
    public static final Item DESTRUCTION_RUNESTONE = registerItem("destruction_runestone", Item::new);
    public static final Item AGILITY_RUNESTONE = registerItem("agility_runestone", Item::new);
    public static final Item DYNAMIC_RUNESTONE = registerItem("dynamic_runestone", Item::new);
    public static final Item INVIGORATING_RUNESTONE = registerItem("invigorating_runestone", Item::new);
    public static final Item FORTIFYING_RUNESTONE = registerItem("fortifying_runestone", Item::new);

    public static void registerItems() {}
}
