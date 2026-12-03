package paris.someadvancements.client;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import paris.someadvancements.SomeAdvancements;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

class AdvancementsProvider extends FabricAdvancementProvider {
//    private static final CompletableFuture<HolderLookup.Provider> registryLookup = ;

    public AdvancementsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }


    @Override
    public void generateAdvancement(HolderLookup.Provider provider, Consumer<AdvancementHolder> consumer) {
        AdvancementHolder getDirt = Advancement.Builder.advancement()
                .display(
                        Items.DIRT, // The display icon
                        Component.literal("Your First Dirt Block"), // The title
                        Component.literal("Now make a house from it"), // The description
                        Identifier.withDefaultNamespace("gui/advancements/backgrounds/adventure"), // Background image for the tab in the advancements page, if this is a root advancement (has no parent)
                        AdvancementType.TASK, // TASK, CHALLENGE, or GOAL
                        true, // Show the toast when completing it
                        true, // Announce it to chat
                        false // Hide it in the advancement tab until it's achieved
                )
                // "got_dirt" is the name referenced by other advancements when they want to have "requirements."
                .addCriterion("got_dirt", InventoryChangeTrigger.TriggerInstance.hasItems(Items.DIRT))
                // Give the advancement an id
                .save(consumer, String.valueOf(Identifier.fromNamespaceAndPath(SomeAdvancements.MOD_ID, "get_dirt")));

    }
}