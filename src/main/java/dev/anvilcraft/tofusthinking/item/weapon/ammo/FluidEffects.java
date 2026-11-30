package dev.anvilcraft.tofusthinking.item.weapon.ammo;

import com.mojang.datafixers.util.Pair;
import dev.anvilcraft.tofusthinking.api.state.StateInstance;
import dev.anvilcraft.tofusthinking.attachment.state.StateManager;
import dev.anvilcraft.tofusthinking.entity.projectile.FluidProjectile;
import dev.anvilcraft.tofusthinking.init.entity.AddonDamageTypes;
import dev.anvilcraft.tofusthinking.init.state.AddonStates;
import dev.anvilcraft.tofusthinking.item.weapon.SprayGun;
import dev.dubhe.anvilcraft.init.block.ModFluidTags;
import dev.dubhe.anvilcraft.init.block.ModFluids;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.common.EffectCures;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class FluidEffects {
    public static FluidEffect NONE = FluidEffect.builder("none").build();
    public static FluidEffect WATER = FluidEffect.builder("water").effect(FluidEffects::water).build();
    public static FluidEffect LAVA = FluidEffect.builder("lava").effect(FluidEffects::lava).speed(1.8F).gravity(0.025F).build();
    public static FluidEffect MILK = FluidEffect.builder("milk").effect(FluidEffects::milk).build();
    public static FluidEffect POTION = FluidEffect.builder("potion").effect(FluidEffects::potion).build();
    public static FluidEffect OIL = FluidEffect.builder("oil").effect(FluidEffects::oil).build();
    public static FluidEffect HONEY = FluidEffect.builder("honey").effect(FluidEffects::honey).speed(1.6F).build();
    public static FluidEffect GEM = FluidEffect.builder("gem").effect(FluidEffects::gem).build();

    private static Map<Fluid, FluidEffect> FLUID_EFFECTS = new HashMap<>();
    private static Map<TagKey<Fluid>, FluidEffect> FLUID_TAG_EFFECTS = new LinkedHashMap<>();

    public static void registerFluid(Fluid fluid, FluidEffect effect){
        if(fluid == null){return;}
        FLUID_EFFECTS.put(fluid, effect);
    }

    public static void registerFluidTag(TagKey<Fluid> tagKey, FluidEffect effect){
        if(tagKey == null){return;}
        FLUID_TAG_EFFECTS.put(tagKey, effect);
    }

    public static void finish(){
        FLUID_EFFECTS = Map.copyOf(FLUID_EFFECTS);
        FLUID_TAG_EFFECTS = Map.copyOf(FLUID_TAG_EFFECTS);
    }

    public static FluidEffect getEffect(FluidStack stack){
        if(stack.isEmpty()){return NONE;}
        Fluid fluid = stack.getFluid();
        FluidEffect effect = FLUID_EFFECTS.get(fluid);
        if(effect != null){return effect;}
        for (TagKey<Fluid> tagKey : FLUID_TAG_EFFECTS.keySet()){
            if(stack.is(tagKey)){return FLUID_TAG_EFFECTS.get(tagKey);}
        }
        return NONE;
    }

    public static boolean water(FluidProjectile projectile, Entity target){
        if(target.isOnFire()){
            target.clearFire();
        }
        if(target instanceof LivingEntity living){
            if(living.isSensitiveToWater()){
                living.hurt(AddonDamageTypes.source(DamageTypes.DROWN, living.level(), projectile, projectile.getOwner()), 6);
            }
        }
        return true;
    }

    public static boolean lava(FluidProjectile projectile, Entity target){
        target.igniteForSeconds(15);
        target.hurt(AddonDamageTypes.source(DamageTypes.LAVA, target.level(), projectile, projectile.getOwner()), 6);
        return true;
    }

    public static boolean milk(FluidProjectile projectile, Entity target){
        if(target instanceof LivingEntity living){
            living.removeEffectsCuredBy(EffectCures.MILK);
            StateManager.cureState(living, EffectCures.MILK);
            return true;
        }
        return false;
    }

    public static boolean potion(FluidProjectile projectile, Entity target){
        if(target instanceof LivingEntity living){
            FluidStack stack = projectile.getFluid();
            PotionContents contents = stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
            contents.forEachEffect(living::addEffect);
            return true;
        }
        return false;
    }

    public static boolean oil(FluidProjectile projectile, Entity target){
        if(target instanceof LivingEntity living){
            StateManager.addState(living, new StateInstance(AddonStates.OIL, 0, 10 * 30, true));
            return true;
        }
        return false;
    }

    public static boolean honey(FluidProjectile projectile, Entity target){
        if(target instanceof LivingEntity living){
            StateInstance vitality = StateManager.getState(living, AddonStates.VITALITY.id());
            if(vitality == null){
                StateManager.addState(living, new StateInstance(AddonStates.VITALITY, 0, 10 * 20, true));
            } else {
                if(vitality.getDuration() < 70 * 20 && !vitality.isInfinite()){
                    StateManager.addState(living, new StateInstance(AddonStates.VITALITY, vitality.getAmplifier(), vitality.getDuration() + 200, vitality.isVisible()));
                }
            }
            return true;
        }
        return false;
    }

    public static boolean gem(FluidProjectile projectile, Entity target){
        if(target instanceof Mob living){
            StateInstance crystallization = StateManager.getState(living, AddonStates.CRYSTALLIZATION.id());
            if(crystallization == null){
                StateManager.addState(living, new StateInstance(AddonStates.CRYSTALLIZATION, 0, 60 * 20, true));
            } else {
                if(crystallization.getDuration() < 60 * 60 * 20 && !crystallization.isInfinite()){
                    StateManager.addState(living, new StateInstance(AddonStates.CRYSTALLIZATION, crystallization.getAmplifier(), crystallization.getDuration() + 1200, crystallization.isVisible()));
                }
            }
            return true;
        }
        return false;
    }

    public static void init(){
        registerFluid(Fluids.WATER, WATER);
        registerFluid(Fluids.LAVA, LAVA);
        registerFluid(NeoForgeMod.MILK.get(), MILK);
        registerFluid(ModFluids.MELT_GEM.get(), GEM);
        registerFluidTag(Tags.Fluids.POTION, POTION);
        registerFluidTag(ModFluidTags.OIL, OIL);
        registerFluidTag(Tags.Fluids.HONEY, HONEY);
    }

    public static final Pair<FluidStack, FluidEffect> EMPTY_PAIR = Pair.of(FluidStack.EMPTY, FluidEffects.NONE);

    public static Pair<FluidStack, FluidEffect> tryGetAvailableFluid(ItemStack stack){
        ItemStack inside = SprayGun.getInside(stack);
        FluidEffect effect;
        if(inside.isEmpty()){return EMPTY_PAIR;}
        IFluidHandlerItem fluidHandler = inside.getCapability(Capabilities.FluidHandler.ITEM);
        if(fluidHandler == null){return EMPTY_PAIR;}
        FluidStack drain = fluidHandler.drain(10, IFluidHandler.FluidAction.SIMULATE);
        if(!drain.isEmpty() && drain.getAmount() >= 10){
            effect = FluidEffects.getEffect(drain);
            if(effect != FluidEffects.NONE){return Pair.of(drain.copyWithAmount(10),effect);}
        }
        int kind = Math.min(fluidHandler.getTanks(), 32);
        for (int i = 0; i < kind; i++) {
            FluidStack fluid = fluidHandler.getFluidInTank(i);
            if(fluid.isEmpty()){continue;}
            effect = FluidEffects.getEffect(drain);
            if(effect == FluidEffects.NONE){continue;}
            FluidStack againDrain = fluidHandler.drain(fluid.copyWithAmount(10), IFluidHandler.FluidAction.SIMULATE);
            if(!againDrain.isEmpty() && againDrain.getAmount() >= 10){return Pair.of(againDrain.copyWithAmount(10), effect);}
        }
        return EMPTY_PAIR;
    }
}
