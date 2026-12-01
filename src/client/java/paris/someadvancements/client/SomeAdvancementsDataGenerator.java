package paris.someadvancements.client;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents.Generate;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderLookup.Provider;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import org.jspecify.annotations.NonNull;
 

public class SomeAdvancementsDataGenerator implements DataGeneratorEntrypoint {
	
	@Override
	public void onInitializeDataGenerator(@NonNull FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = generator.createPack();
 
    	pack.addProvider(AdvancementsProvider::new);
	}
	static class AdvancementsProvider extends FabricAdvancementProvider {
        private static CompletableFuture<Provider> registryLookup;

		protected AdvancementsProvider(FabricPackOutput dataGenerator) {
            super(dataGenerator, registryLookup);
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
