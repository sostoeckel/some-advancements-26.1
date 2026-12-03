package paris.someadvancements.client;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

// import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
// import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
// import net.minecraft.advancements.Advancement;
// import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderLookup.Provider;
// import net.minecraft.data.DataGenerator;
// import net.minecraft.resources.Identifier;
// import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;
// import java.util.function.Consumer;

import org.jspecify.annotations.NonNull;

import static paris.someadvancements.SomeAdvancements.LOGGER;

// import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
// import net.minecraft.advancement.*; // for some reason these imports both don't work and don't do anything lmao

public class SomeAdvancementsDataGenerator implements DataGeneratorEntrypoint {
 
    public static CompletableFuture<Provider> registryLookup;

	@Override
    public void onInitializeDataGenerator(@NonNull FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        LOGGER.info("Initialize data generator!");
        pack.addProvider(AdvancementsProvider::new);
    }
 
//
}