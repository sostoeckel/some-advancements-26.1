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
import net.minecraft.world.entity.EntityType;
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
import net.minecraft.advancements.criterion.EntityPredicate.Builder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.data.recipes.packs.VanillaRecipeProvider;
import net.minecraft.core.registries.Registries;

import com.google.common.collect.Sets;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.AdvancementRequirements.Strategy;
import net.minecraft.advancements.criterion.DistancePredicate;
import net.minecraft.advancements.criterion.EntityEquipmentPredicate;
import net.minecraft.advancements.criterion.EntityPredicate;
import net.minecraft.advancements.criterion.LightningBoltPredicate;
import net.minecraft.advancements.criterion.TagPredicate;
import net.minecraft.advancements.criterion.EntityPredicate.Builder;
import net.minecraft.advancements.criterion.LootTableTrigger.TriggerInstance;
import net.minecraft.advancements.criterion.MinMaxBounds.Doubles;
import net.minecraft.advancements.criterion.MinMaxBounds.Ints;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Vec3i;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.component.predicates.DataComponentPredicates;
import net.minecraft.core.component.predicates.JukeboxPlayablePredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.data.recipes.packs.VanillaRecipeProvider;
import net.minecraft.data.recipes.packs.VanillaRecipeProvider.TrimTemplate;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterList.Preset;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ComparatorBlock;
import net.minecraft.world.level.block.CopperBulbBlock;
import net.minecraft.world.level.block.CreakingHeartBlock;
import net.minecraft.world.level.block.VaultBlock;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import net.minecraft.world.level.block.entity.PotDecorations;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.CreakingHeartState;
import net.minecraft.world.level.levelgen.structure.BuiltinStructures;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import org.slf4j.Logger;


class AdvancementsProvider extends FabricAdvancementProvider {

    private static Criterion<net.minecraft.advancements.criterion.UsingItemTrigger.TriggerInstance> lookAtThroughItem(
        final Builder lookingAt, final net.minecraft.advancements.criterion.ItemPredicate.Builder with
    ) {
        return net.minecraft.advancements.criterion.UsingItemTrigger.TriggerInstance.lookingAt(
            Builder.entity().subPredicate(net.minecraft.advancements.criterion.PlayerPredicate.Builder.player().setLookingAt(lookingAt).build()), with
        );
    }

    public AdvancementsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }
    public void generate(final Provider registries, final Consumer<AdvancementHolder> output) {
      // TODO document why this method is empty
    }

    @SuppressWarnings("null")
    @Override // ignore all the yellow
    public void generateAdvancement(HolderLookup.Provider provider, final Consumer<AdvancementHolder> consumer) {
        HolderLookup<EntityType<?>> entityTypes = registries.lookupOrThrow(Registries.ENTITY_TYPE);
        HolderLookup<Item> items = registries.lookupOrThrow(Registries.ITEM);
        HolderLookup<Block> blocks = registries.lookupOrThrow(Registries.BLOCK);
        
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
                LOGGER.info(getDirt.toString());

        AdvancementHolder salmonballistic = Advancement.Builder.advancement() // salmonballistic advancement
                .display(
                    Items.SALMON,
                    Component.literal("Salmonballistic"),
                    Component.literal("Fish fish fish fish fish."),
                    null,
                    AdvancementType.GOAL,
                    true,
                    true,
                    false
                )
                .rewards(net.minecraft.advancements.AdvancementRewards.Builder.experience(85)) // xp given
                .addCriterion("kill_salmon", net.minecraft.advancements.criterion.KilledByArrowTrigger.TriggerInstance.crossbowKilled(items, Ints.exactly(5)))
                .save(consumer, String.valueOf(Identifier.fromNamespaceAndPath(SomeAdvancements.MOD_ID, "salmonballistic")));
                LOGGER.info(salmonballistic.toString());

        AdvancementHolder isItWarden = Advancement.Builder.advancement() // Is It a Warden advancement
                .display(
                    Items.SPYGLASS,
                    Component.literal("Is it a Warden?"),
                    Component.literal("Yep."),
                    null,
                    AdvancementType.TASK,
                    true,
                    true,
                    false
                )
                .addCriterion("spyglass_at_warden", lookAtThroughItem(
                    Builder.entity().of(entityTypes, EntityType.WARDEN), net.minecraft.advancements.criterion.ItemPredicate.Builder.item().of(items, Items.SPYGLASS))
                )
                .save(consumer, String.valueOf(Identifier.fromNamespaceAndPath(SomeAdvancements.MOD_ID, "is_warden")));
                LOGGER.info(isItWarden.toString());

        
    }           
}