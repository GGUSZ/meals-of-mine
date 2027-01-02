package io.github.ggusz.mealsofmine.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoods {

    public static final FoodProperties SNACK = (new FoodProperties.Builder().nutrition(2).saturationModifier(.25f).build());

    public static final FoodProperties SOUP = (new FoodProperties.Builder().nutrition(8).saturationModifier(1.0f).build());



    public static final Consumable CHOCOLATE_BAR_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(0.8f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 200)))
            .build();
    public static final Consumable PIGIN_BAR_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(0.8f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 200)))
            .build();


    public static final Consumable SOUP_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(0.8f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1)))

            .build();
}
