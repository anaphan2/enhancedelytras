package com.anaphan.enhancedelytras.registry;

import com.anaphan.enhancedelytras.Constants;
import com.anaphan.enhancedelytras.platform.Services;
import com.anaphan.enhancedelytras.platform.util.RegistryHandle;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.Map;

public final class ModCreativeTabs {
    private ModCreativeTabs() {}

    public static final RegistryHandle<CreativeModeTab> ELYTRAS_TAB = Services.REGISTRY.registerCreativeTab(
            "elytras_tab",
            () -> new ItemStack(ModItems.WEIGHTED_ELYTRA.get()),
            creativeTabOutput ->
                    BuiltInRegistries.ITEM.stream()
                            .filter(item -> BuiltInRegistries.ITEM.getKey(item).getNamespace().equals(Constants.MOD_ID))
                            .forEachOrdered(creativeTabOutput::accept)
    );

    public static void init() {}


}
