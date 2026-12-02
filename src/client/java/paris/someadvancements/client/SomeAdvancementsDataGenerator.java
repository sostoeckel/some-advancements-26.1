package paris.someadvancements.client;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import org.jspecify.annotations.NonNull;

// import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
// import net.minecraft.advancement.*; // for some reason these imports both don't work and don't do anything lmao

public class SomeAdvancementsDataGenerator implements DataGeneratorEntrypoint {
 
    public static CompletableFuture<Provider> registryLookup;

	@Override
    public void onInitializeDataGenerator(@NonNull FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
 
        pack.addProvider(AdvancementsProvider::new);
    }
 
    static class AdvancementsProvider extends FabricAdvancementProvider {
        protected AdvancementsProvider(FabricPackOutput dataGenerator) {
            super(dataGenerator, registryLookup);
		
	@Override
	public void generateAdvancement(Consumer<AdvancementEntry> consumer) {
        AdvancementEntry rootAdvancement = Advancement.Builder.create()
                .display(
                        Items.DIRT, // The display icon
                        Text.literal("Your First Dirt Block"), // The title
                        Text.literal("Now make a three by three"), // The description
                        new Identifier("textures/gui/advancements/backgrounds/adventure.png"), // Background image used
                        AdvancementFrame.TASK, // Options: TASK, CHALLENGE, GOAL
                        true, // Show toast top right
                        true, // Announce to chat
                        false // Hidden in the advancement tab
                )
                // The first string used in criterion is the name referenced by other advancements when they want to have 'requirements'
                .criterion("got_dirt", InventoryChangedCriterion.Conditions.items(Items.DIRT))
                .build(consumer, "MOD_ID" + "/root");
        }
    }
 
        public void generateAdvancement(Consumer<Advancement> consumer) {
            // 
            // We will create our custom advancements here...
            //
        }

		@Override
		public void generateAdvancement(@NonNull Provider registryLookup, @NonNull Consumer<AdvancementHolder> consumer) {
			// TODO Auto-generated method stub
			throw new UnsupportedOperationException("Unimplemented method 'generateAdvancement'");
		}
    }
}