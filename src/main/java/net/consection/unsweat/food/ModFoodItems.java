package net.consection.unsweat.food;

import net.consection.unsweat.sound.ModSounds;
import net.fabricmc.fabric.api.item.v1.FabricItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.List;
//import net.minecraft.world.item.Item;

public class ModFoodItems {
    public static final Consumable BUTTER_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SATURATION, 5 * 20, 1)))
            .sound(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.BUTTER_EAT))
//            .sound(SoundEvents.GENERIC_EAT)
            .build();
    public static final FoodProperties BUTTER = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(.25f)
            .build();

    public static final List<MobEffectInstance> MobEffectsCheesecake = List.of(
            new MobEffectInstance(MobEffects.ABSORPTION, 40 * 20, 10),
            new MobEffectInstance(MobEffects.HEALTH_BOOST, 15 * 20, 10),
            new MobEffectInstance(MobEffects.STRENGTH, 2 * 60 * 20, 4));

    public static final Consumable CHEESECAKE_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(MobEffectsCheesecake))
            .sound(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.BUTTER_EAT))
            .build();

    public static final FoodProperties CHEESECAKE = new FoodProperties.Builder()
            .nutrition(24)
            .saturationModifier(.5f)
            .build();
}
