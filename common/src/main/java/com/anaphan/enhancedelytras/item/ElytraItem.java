package com.anaphan.enhancedelytras.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Unit;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ElytraItem extends Item {
    public ElytraItem(Properties properties) {
        super(
                properties
                        .stacksTo(1)
                        .rarity(Rarity.EPIC)
                        .component(DataComponents.GLIDER, Unit.INSTANCE)
        );
    }
}
