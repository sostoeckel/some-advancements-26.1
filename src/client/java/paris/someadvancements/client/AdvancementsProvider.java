package paris.someadvancements.client;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.advancements.criterion.KilledByArrowTrigger;
import net.minecraft.advancements.criterion.UsedTotemTrigger;
import net.minecraft.advancements.criterion.UsingItemTrigger;
import net.minecraft.client.renderer.item.properties.numeric.UseDuration;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import paris.someadvancements.SomeAdvancements;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;


import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;


class AdvancementsProvider extends FabricAdvancementProvider {

    public AdvancementsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @SuppressWarnings("null")
    @Override // ignore all the yellow
    public void generateAdvancement(HolderLookup.Provider provider, Consumer<AdvancementHolder> consumer) {
        AdvancementHolder getDirt = Advancement.Builder.advancement() // example advancement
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
                LOGGER.info(getDirt.toString()); // to get yellow out so I can read it

        AdvancementHolder isItWarden = Advancement.Builder.advancement() // use spyglass to look at warden for this advancement
                .display(
                    Items.WARDEN_SPAWN_EGG,
                    Component.literal("Is it a Warden?"),
                    Component.literal("Yep."),
                    Identifier.withDefaultNamespace("gui/advancements/backgrounds/adventure"),
                    AdvancementType.TASK,
                    true,
                    true,
                    false
                )
                .addCriterion("use_spyglass", UsingItemTrigger.TriggerInstance.UsedTotemTrigger(itemLookup, Items.SPYGLASS)) // figure out trigger
                .save(consumer, String.valueOf(Identifier.fromNamespaceAndPath(SomeAdvancements.MOD_ID, "use_spyglass")));
                LOGGER.info(isItWarden.toString());

        AdvancementHolder salmonballistic = Advancement.Builder.advancement() // salmonballistic
                .display(
                    Items.SALMON,
                    Component.literal("Salmonballistic"),
                    Component.literal("Fish fish fish fish fish."),
                    Identifier.withDefaultNamespace("gui/advancements/backgrounds/adventure"),
                    AdvancementType.GOAL,
                    true,
                    true,
                    false
                )
                .addCriterion("kill_salmon", KilledByArrowTrigger.TriggerInstance.(Items.CROSSBOW)) // figure out trigger
                .save(consumer, String.valueOf(Identifier.fromNamespaceAndPath(SomeAdvancements.MOD_ID, "kill_salmon")));
                LOGGER.info(salmonballistic.toString());
        
    }           
}