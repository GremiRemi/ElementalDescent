package net.elementaldescent.datagen;

import net.elementaldescent.item.custom_items.EndItems;
import net.elementaldescent.item.custom_items.SilverItems;
import net.elementaldescent.tags.ElementalDescentTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

import static net.elementaldescent.item.ElementalDescentItems.getID;

public class ItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
    public ItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(ElementalDescentTags.Items.ENDERITE_TOOL_MATERIALS)
                .add(getID(EndItems.ENDERITE_INGOT));

        builder(ElementalDescentTags.Items.SILVER_TOOL_MATERIALS)
                .add(getID(SilverItems.SILVER_INGOT));
    }
}
