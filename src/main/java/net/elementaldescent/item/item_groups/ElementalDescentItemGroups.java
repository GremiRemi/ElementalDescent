package net.elementaldescent.item.item_groups;

import net.elementaldescent.ElementalDescent;
import net.elementaldescent.item.item_groups.groups.*;

public class ElementalDescentItemGroups {
    public static void registerElementalDescentItemGroups() {
        ElementalDescent.LOGGER.info("Registering Item Groups for " + ElementalDescent.MOD_ID);
        ElementalItemGroup.registerItemGroup();
        AbyssItemGroup.registerItemGroup();
        EndItemGroup.registerItemGroup();
        NetherItemGroup.registerItemGroup();
        OverworldItemGroup.registerItemGroup();
        MiscellaneousItemGroup.registerItemGroup();


    }
}
