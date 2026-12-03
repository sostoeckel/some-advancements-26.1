package paris.someadvancements.client;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

import net.minecraft.core.HolderLookup.Provider;

import java.util.concurrent.CompletableFuture;

import org.jspecify.annotations.NonNull;

import static paris.someadvancements.SomeAdvancements.LOGGER;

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