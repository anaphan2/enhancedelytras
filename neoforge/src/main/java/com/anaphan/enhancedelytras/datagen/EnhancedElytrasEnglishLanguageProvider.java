package com.anaphan.enhancedelytras.datagen;

import com.anaphan.enhancedelytras.Constants;
import com.anaphan.enhancedelytras.registry.ModCreativeTabs;
import com.anaphan.enhancedelytras.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class EnhancedElytrasEnglishLanguageProvider extends LanguageProvider {
    public EnhancedElytrasEnglishLanguageProvider(PackOutput output) {
        super(output, Constants.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add(ModItems.WEIGHTED_ELYTRA.get(), "Weighted Elytra");

        add(ModItems.WOODEN_BLADED_ELYTRA.get(), "Wooden Bladed Elytra");
        add(ModItems.STONE_BLADED_ELYTRA.get(), "Stone Bladed Elytra");
        add(ModItems.COPPER_BLADED_ELYTRA.get(), "Copper Bladed Elytra");
        add(ModItems.IRON_BLADED_ELYTRA.get(), "Iron Bladed Elytra");
        add(ModItems.GOLD_BLADED_ELYTRA.get(), "Gold Bladed Elytra");
        add(ModItems.DIAMOND_BLADED_ELYTRA.get(), "Diamond Bladed Elytra");
        add(ModItems.NETHERITE_BLADED_ELYTRA.get(), "Netherite Bladed Elytra");

        add(ModCreativeTabs.ELYTRAS_TAB.get().getDisplayName(), "Enhanced Elytras");
    }

    private void add(Component component, String value) {
        if(component.getContents() instanceof TranslatableContents translatableContents) {
            add(translatableContents.getKey(), value);
        }
    }
}
