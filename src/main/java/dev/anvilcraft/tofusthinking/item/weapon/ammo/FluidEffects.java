package dev.anvilcraft.tofusthinking.item.weapon.ammo;

import com.mojang.datafixers.util.Pair;
import dev.anvilcraft.tofusthinking.api.state.StateInstance;
import dev.anvilcraft.tofusthinking.attachment.state.StateManager;
import dev.anvilcraft.tofusthinking.entity.projectile.FluidProjectile;
import dev.anvilcraft.tofusthinking.init.entity.AddonDamageTypes;
import dev.anvilcraft.tofusthinking.init.state.AddonStates;
import dev.anvilcraft.tofusthinking.item.armor.ConcreteArmor;
import dev.anvilcraft.tofusthinking.item.weapon.SprayGun;
import dev.anvilcraft.tofusthinking.util.ItemUtil;
import dev.dubhe.anvilcraft.block.state.Color;
import dev.dubhe.anvilcraft.fluid.CementFluid;
import dev.dubhe.anvilcraft.init.block.ModFluidTags;
import dev.dubhe.anvilcraft.init.block.ModFluids;
import dev.dubhe.anvilcraft.init.item.ModComponents;
import dev.dubhe.anvilcraft.util.LiquidEnchantmentUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.common.EffectCures;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.*;

public class FluidEffects {
    public static FluidEffect NONE = FluidEffect.builder("none").build();
    public static FluidEffect WATER = FluidEffect.builder("water").effect(FluidEffects::water).build();
    public static FluidEffect LAVA = FluidEffect.builder("lava").effect(FluidEffects::lava).speed(1.8F).gravity(0.025F).build();
    public static FluidEffect MILK = FluidEffect.builder("milk").effect(FluidEffects::milk).build();
    public static FluidEffect SNOW = FluidEffect.builder("snow").effect(FluidEffects::snow).build();
    public static FluidEffect POTION = FluidEffect.builder("potion").effect(FluidEffects::potion).build();
    public static FluidEffect OIL = FluidEffect.builder("oil").effect(FluidEffects::oil).build();
    public static FluidEffect HONEY = FluidEffect.builder("honey").effect(FluidEffects::honey).speed(1.6F).build();
    public static FluidEffect GEM = FluidEffect.builder("gem").effect(FluidEffects::gem).build();
    public static FluidEffect CEMENT = FluidEffect.builder("cement").amount(20).effect(FluidEffects::cement).speed(1.2F).build();
    public static FluidEffect ENCHANTMENT = FluidEffect.builder("enchantment").amount(8).effect(FluidEffects::enchant).build();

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

    public static boolean snow(FluidProjectile projectile, Entity target){
        if(target == projectile.getOwner()){return false;}
        target.clearFire();
        if(target.getTicksFrozen() < target.getTicksRequiredToFreeze() * 5){
            target.setTicksFrozen(target.getTicksFrozen() + 60 + target.getTicksRequiredToFreeze()/2);
        }
        target.hurt(AddonDamageTypes.source(DamageTypes.FREEZE, target.level(), projectile, projectile.getOwner()), 4);
        return true;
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

    private static final EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    public static boolean cement(FluidProjectile projectile, Entity target){
        if(target instanceof LivingEntity living){
            StateInstance solidify = StateManager.getState(living, AddonStates.SOLIDIFY.id());
            if(solidify == null){
                StateManager.addState(living, new StateInstance(AddonStates.SOLIDIFY, 0, 20 * 20, true));
            } else {
                if(solidify.getDuration() < 100 * 20 && !solidify.isInfinite()){
                    StateManager.addState(living, new StateInstance(AddonStates.SOLIDIFY, solidify.getAmplifier(), solidify.getDuration() + 20 * 20, solidify.isVisible()));
                } else {
                    StateManager.removeState(living, AddonStates.SOLIDIFY.id());
                    if(living.canUseSlot(EquipmentSlot.BODY)){
                        return true;
                    }
                    int init = living.getRandom().nextInt(4);
                    for (int i = 0; i < 4; i++) {
                        int random = init + i;
                        if(random >= 4){random -= 4;}
                        EquipmentSlot slot = slots[random];
                        if(living.getItemBySlot(slot).isEmpty()){
                            Color color = getColor(projectile.getFluid().getFluid());
                            int rgb = color.dyeItem() instanceof DyeItem dyeItem ? dyeItem.getDyeColor().getTextColor() : -1;
                            ItemStack armor = ConcreteArmor.getItemForSlot(slot).getDefaultInstance();
                            armor.set(DataComponents.DYED_COLOR, new DyedItemColor(rgb, true));
                            living.setItemSlot(slot, armor);
                            return true;
                        }
                    }
                    for (int i = 0; i < 4; i++) {
                        int random = init + i;
                        if(random >= 4){random -= 4;}
                        EquipmentSlot slot = slots[random];
                        ItemStack stack = living.getItemBySlot(slot);
                        if(stack.getItem() instanceof ConcreteArmor && stack.getDamageValue() > 0){
                            stack.setDamageValue(0);
                            return true;
                        }
                    }

                }
            }
            return true;
        }
        return false;
    }

    public static boolean enchant(FluidProjectile projectile, Entity target){
        if(target instanceof LivingEntity living){
            projectile.setPierceLevel(-1);
            FluidStack stack = projectile.getFluid();
            int amount = stack.getAmount();
            if(amount <= 0){return false;}

            boolean hasRun = false;

            Optional<Holder<Enchantment>> holderOptional = LiquidEnchantmentUtil.getEnchantment(stack);
            if(holderOptional.isPresent()){
                int rank = LiquidEnchantmentUtil.levelForAmount(amount);
                Holder<Enchantment> holder = holderOptional.get();
                if(holder.is(EnchantmentTags.CURSE)){return false;}
                rank = Mth.clamp(rank, 0, holder.value().getMaxLevel());

                for (EquipmentSlot slot : EquipmentSlot.values()){
                    ItemStack item = living.getItemBySlot(slot);
                    if(ItemUtil.tryEnchant(item, holder, rank)){
                        hasRun = true;
                        item.enchant(holder, rank);
                        int consume = 1 << rank;
                        if(amount - consume > 0){
                            stack.shrink(consume);
                        } else {
                            projectile.setFluid(new FluidStack(ModFluids.LIQUID_ENCHANTMENT, 16));
                        }
                        break;
                    }
                }
            } else {
                for (EquipmentSlot slot : EquipmentSlot.values()){
                    ItemStack item = living.getItemBySlot(slot);
                    if(item.isEmpty() || !item.isEnchanted()){continue;}
                    ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(EnchantmentHelper.getEnchantmentsForCrafting(item));
                    Set<Holder<Enchantment>> set = mutable.keySet();
                    if(set.isEmpty()){continue;}
                    Holder<Enchantment> holder = set.iterator().next();
                    int rank = mutable.getLevel(holder);
                    set.remove(holder);
                    hasRun = true;
                    EnchantmentHelper.setEnchantments(item, mutable.toImmutable());
                    FluidStack enchant = new FluidStack(ModFluids.LIQUID_ENCHANTMENT,1 << Math.max(0, rank));
                    enchant.set(ModComponents.LIQUID_ENCHANTMENT, holder.unwrapKey().orElseThrow());
                    break;
                }
            }
            return hasRun;
        }
        return false;
    }

    public static Color getColor(Fluid fluid){
        if(fluid instanceof CementFluid){
            for (Map.Entry<Color, DeferredHolder<Fluid, BaseFlowingFluid>> entry: ModFluids.SOURCE_CEMENTS.entrySet()){
                if(entry.getValue().getDelegate().value() == fluid){
                    return entry.getKey();
                }
            }
        }
        return Color.WHITE;
    }

    public static void init(){
        registerFluid(Fluids.WATER, WATER);
        registerFluid(Fluids.LAVA, LAVA);
        registerFluid(NeoForgeMod.MILK.get(), MILK);
        registerFluid(ModFluids.MELT_GEM.get(), GEM);
        registerFluid(ModFluids.LIQUID_ENCHANTMENT.get(), ENCHANTMENT);
        registerFluid(ModFluids.POWDER_SNOW.get(), SNOW);
        registerFluidTag(Tags.Fluids.POTION, POTION);
        registerFluidTag(ModFluidTags.OIL, OIL);
        registerFluidTag(Tags.Fluids.HONEY, HONEY);
        registerFluidTag(ModFluidTags.CEMENT, CEMENT);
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
            if(effect != FluidEffects.NONE){
                int realAmount = effect.amount();
                if(realAmount != 10){
                    FluidStack drain1 = fluidHandler.drain(realAmount, IFluidHandler.FluidAction.SIMULATE);
                    if(!drain1.isEmpty() && drain1.getAmount() >= realAmount){
                        return Pair.of(drain.copyWithAmount(realAmount),effect);
                    }
                } else {
                    return Pair.of(drain.copyWithAmount(10),effect);
                }
            }
        }
        int kind = Math.min(fluidHandler.getTanks(), 32);
        for (int i = 0; i < kind; i++) {
            FluidStack fluid = fluidHandler.getFluidInTank(i);
            if(fluid.isEmpty()){continue;}
            effect = FluidEffects.getEffect(drain);
            if(effect == FluidEffects.NONE){continue;}
            FluidStack againDrain = fluidHandler.drain(fluid.copyWithAmount(effect.amount()), IFluidHandler.FluidAction.SIMULATE);
            if(!againDrain.isEmpty() && againDrain.getAmount() >= effect.amount()){return Pair.of(againDrain.copyWithAmount(effect.amount()), effect);}
        }
        return EMPTY_PAIR;
    }
}
