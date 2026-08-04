package com.anaphan.enhancedelytras;

import com.anaphan.enhancedelytras.datagen.*;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public final class DataGenerators {
    private DataGenerators() {}

    public static void onGatherClientData(GatherDataEvent.Client event) {
        event.createProvider(EnhancedElytrasModelProvider::new);
        event.createProvider(EnhancedElytrasEnglishLanguageProvider::new);
        event.createProvider(EnhancedElytrasItemTagProvider::new);
        event.createProvider(EnhancedElytrasEquipmentAssetProvider::new);
        event.createProvider(EnhancedElytrasRecipeProvider.Runner::new);
    }
}
