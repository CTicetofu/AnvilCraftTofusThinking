package dev.anvilcraft.tofusthinking.event;

import dev.anvilcraft.tofusthinking.attachment.magic.CooldownManager;
import dev.anvilcraft.tofusthinking.attachment.magic.DeeperEnderChest;
import dev.anvilcraft.tofusthinking.attachment.state.StateManager;
import dev.anvilcraft.tofusthinking.entity.ExtraDamageSource;
import dev.anvilcraft.tofusthinking.entity.projectile.GemMissile;
import dev.anvilcraft.tofusthinking.entity.projectile.Meteor;
import dev.anvilcraft.tofusthinking.init.AddonMobEffects;
import dev.anvilcraft.tofusthinking.init.block.AddonBlocks;
import dev.anvilcraft.tofusthinking.init.entity.AddonDamageTypeTags;
import dev.anvilcraft.tofusthinking.init.entity.AddonDamageTypes;
import dev.anvilcraft.tofusthinking.init.item.AddonComponents;
import dev.anvilcraft.tofusthinking.init.item.AddonItems;
import dev.anvilcraft.tofusthinking.init.state.AddonStates;
import dev.anvilcraft.tofusthinking.item.OnEnderChestInventoryTick;
import dev.anvilcraft.tofusthinking.item.weapon.OriginalConduitStaff;
import dev.anvilcraft.tofusthinking.item.weapon.StarOfTheSea;
import dev.anvilcraft.tofusthinking.mobEffect.NotApplyEffect;
import dev.anvilcraft.tofusthinking.api.state.StateInstance;
import dev.dubhe.anvilcraft.init.enchantment.ModEnchantments;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.EffectCures;
import net.neoforged.neoforge.common.damagesource.DamageContainer;
import net.neoforged.neoforge.event.enchanting.EnchantedEntityLootEvent;
import net.neoforged.neoforge.event.entity.EntityInvulnerabilityCheckEvent;
import net.neoforged.neoforge.event.entity.ProjectileImpactEvent;
import net.neoforged.neoforge.event.entity.living.*;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.Iterator;
import java.util.function.Consumer;

@EventBusSubscriber
public class LivingEventHandler {
    @SubscribeEvent
    public static void onLivingHeal(LivingHealEvent event){
        LivingEntity entity = event.getEntity();
        if(entity.hasEffect(AddonMobEffects.CURSE.getDelegate())){event.setCanceled(true);}
        DamageSource source = entity.getLastDamageSource();
        if(source != null){
            if(source.is(AddonDamageTypeTags.REWIND)){event.setCanceled(true);}
        }
        StateInstance vitality = StateManager.getState(entity, AddonStates.VITALITY.id());
        if(vitality != null){
            if(vitality.getDuration() > 60 * 20){
                StateManager.addState(entity, new StateInstance(AddonStates.VITALITY, vitality.getAmplifier(), 100 * 20, vitality.isVisible()));
            }
            event.setAmount(event.getAmount() * 2);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onLivingBreath(LivingBreatheEvent event){
        if(event.getEntity() instanceof ServerPlayer player){
            if(CooldownManager.isOnCooldown(player, OriginalConduitStaff.BREATH)){
                int max = player.getMaxAirSupply();
                event.setCanBreathe(true);
                event.setConsumeAirAmount(0);
                event.setRefillAirAmount(max);
                if(player.getAirSupply() < max){
                    //如果你觉得这个写的很奇怪，那你不该问我
                    player.getEntityData().set(LivingEntity.DATA_AIR_SUPPLY_ID,max);
                }
            }
        }
    }

    @SubscribeEvent
    public static void onLivingGetEffect(MobEffectEvent.Applicable event){
        MobEffectInstance instance = event.getEffectInstance();
        MobEffect effect = instance.getEffect().value();
        LivingEntity target = event.getEntity();
        if(target.getItemBySlot(EquipmentSlot.HEAD).is(AddonBlocks.MUSHROOM_COW_IN_JAR.asItem()) && instance.getCures().contains(EffectCures.MILK)){
            event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
        }
        if(target.getItemBySlot(EquipmentSlot.HEAD).has(AddonComponents.ANTIDOTE) && effect.getCategory() == MobEffectCategory.HARMFUL){
            if((instance.duration <= 200 && instance.duration >= 0) || target.getRandom().nextBoolean()){event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);}
        }
        if(effect instanceof NotApplyEffect notApplyEffect && notApplyEffect.isNotApply(instance,target)){
            event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
        }
        if(effect == MobEffects.MOVEMENT_SLOWDOWN.value() && AddonItems.SPEED_CHARM.get().isEquippedBy(target)){
            event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onEntityInvulnerability(EntityInvulnerabilityCheckEvent event){
        Entity entity = event.getEntity();
        DamageSource source = event.getSource();
        if(entity instanceof LivingEntity target){
            if(target.getItemBySlot(EquipmentSlot.FEET).is(AddonItems.BOUNCE_BOOTS) && source.is(DamageTypeTags.IS_FALL)){
                event.setInvulnerable(true);
            }
            if(source.is(DamageTypeTags.IS_FIRE) && StateManager.hasState(target, AddonStates.OIL.id())){
                event.setInvulnerable(false);
            }
        }
        if(entity instanceof ItemEntity item){
            if(!source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && item.getItem().has(AddonComponents.IMMORTAL)){event.setInvulnerable(true);}
        }
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onLivingFall(LivingFallEvent event){
        LivingEntity entity = event.getEntity();
        if(entity.getItemBySlot(EquipmentSlot.FEET).is(AddonItems.BOUNCE_BOOTS)){
            event.setDistance(0);
        }
    }

    @SubscribeEvent
    public static void onLivingAddEffect(MobEffectEvent.Added event){
        MobEffectInstance instance = event.getEffectInstance();
        MobEffect effect = instance.getEffect().value();
        LivingEntity target = event.getEntity();
        if(target.getItemBySlot(EquipmentSlot.HEAD).has(AddonComponents.ANTIDOTE) && effect.getCategory() == MobEffectCategory.HARMFUL){
            if(instance.duration > 0){
                int leftDuration = instance.duration;
                leftDuration /= 5;
                if(effect.shouldApplyEffectTickThisTick(leftDuration,instance.amplifier) && leftDuration > 1){leftDuration -= 1;}
                instance.duration = leftDuration;
            }
        }
    }

    @SubscribeEvent
    public static void onCrit(CriticalHitEvent event){
        if(event.getEntity().getMainHandItem().has(AddonComponents.HEAVY_HIT)){
            event.setDamageMultiplier(event.getDamageMultiplier() + 0.5F);
        }
    }


    @SubscribeEvent
    public static void onLivingBlock(LivingShieldBlockEvent event){
        LivingEntity entity = event.getEntity();
        DamageSource source = event.getDamageSource();
        if(source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)){return;}
        if(entity instanceof Player player && StarOfTheSea.isCanBlock(player)){
            event.setBlocked(true);
            boolean perfectBlock = player.getTicksUsingItem() >= 5 && player.getTicksUsingItem() <= 20;
            if(!source.is(DamageTypeTags.BYPASSES_SHIELD) || (perfectBlock && source.is(AddonDamageTypeTags.CAN_PERFECT_BLOCK))){
                ItemStack stack = player.getUseItem();
                if(perfectBlock && source.getDirectEntity() instanceof LivingEntity attacker){
                    if(stack.getOrDefault(AddonComponents.EFFECT_TICK,0) != player.tickCount && source.getEntity() != player){
                        float amount = event.getOriginalBlockedDamage();
                        amount += player.getUsedItemHand() == InteractionHand.MAIN_HAND ? (float)attacker.getAttributeValue(Attributes.ATTACK_DAMAGE) : 0;
                        if(player.invulnerableTime <= 10 || source.is(DamageTypeTags.BYPASSES_COOLDOWN)){attacker.invulnerableTime = 0;}
                        player.invulnerableTime = Math.min(player.invulnerableTime,15);
                        attacker.hurt(AddonDamageTypes.counter(player.level(),player), amount);
                        stack.set(AddonComponents.EFFECT_TICK,player.tickCount);
                    }
                }
                if(perfectBlock && source.is(AddonDamageTypeTags.CAN_PERFECT_BLOCK)){
                    StarOfTheSea.dealAbsorb(stack,source);
                }
            } else {
                event.setBlockedDamage(event.getBlockedDamage() * 0.5F);
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerAttack(AttackEntityEvent event){
        if(event.getEntity() instanceof ServerPlayer player){
            if(player.getItemBySlot(EquipmentSlot.FEET).has(AddonComponents.OVER_HEAVY) && !CooldownManager.isOnCooldown(player, "over_heavy")){
                float fall = player.fallDistance;
                if(fall > 0){
                    if(!player.onGround()){
                        player.fallDistance *= 1.5F;
                        player.fallDistance += 1F;
                    }
                    CooldownManager.addCooldownServer(player, "over_heavy", 2);
                }
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event){
        Player player = event.getEntity();
        if(player.isAlive()){
            int index = 1000;
            for (ItemStack stack : player.getEnderChestInventory().getItems()){
                if(stack.getItem() instanceof OnEnderChestInventoryTick tick){
                    tick.inventoryTick(stack, player.level(), player, index);
                }
                index++;
            }
            if(player.level().isClientSide){return;}
            for(ItemStack stack : DeeperEnderChest.get(player).getItems()){
                if(stack.getItem() instanceof OnEnderChestInventoryTick tick){
                    tick.inventoryTick(stack, player.level(), player, index);
                }
                index++;
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGH,receiveCanceled = true)
    public static void onHighLivingInComing(LivingIncomingDamageEvent event){
        DamageSource source = event.getSource();
        LivingEntity target = event.getEntity();
        Entity direct = source.getDirectEntity();

        if(source.is(AddonDamageTypeTags.FIRE_LIKE) && StateManager.hasState(target, AddonStates.OIL.id())){
            event.setAmount(event.getAmount() * 2.0F);
        }
        if(source.is(DamageTypeTags.IS_FIRE) || source.is(DamageTypeTags.IS_FREEZING)){
            if(target.hasEffect(AddonMobEffects.TEMPERATURE_TOLERANCE)){event.setCanceled(true);}
        }
        if(target.getItemBySlot(EquipmentSlot.CHEST).has(AddonComponents.DENSE)){
            event.addReductionModifier(DamageContainer.Reduction.ARMOR,(LivingEventHandler::plusDefense));
            event.addReductionModifier(DamageContainer.Reduction.ENCHANTMENTS,(LivingEventHandler::plusDefense));
        }
        if(direct instanceof Meteor || (direct instanceof GemMissile missile&&missile.lowMagicResist)){
            event.addReductionModifier(DamageContainer.Reduction.MOB_EFFECTS,(LivingEventHandler::lowMagicAbsorb));
            event.addReductionModifier(DamageContainer.Reduction.ENCHANTMENTS,(LivingEventHandler::lowMagicAbsorb));
            event.addReductionModifier(DamageContainer.Reduction.ABSORPTION,(LivingEventHandler::lowMagicAbsorb));
        }
        if(AddonItems.ELASTIC_ANTI_FIRE_SHIELD.get().isEquippedBy(target)){
            if(direct instanceof LivingEntity living){
                Vec3 offset = living.position().subtract(target.position()).normalize();
                living.knockback(0.4F,-offset.x,-offset.z);
                if(living.onGround()){living.push(0,0.05,0);}
                living.hurtMarked = true;
                living.push(offset.multiply(1,0,1).scale(0.4F));
            }
            if(source.is(DamageTypeTags.IS_EXPLOSION)){
                event.setAmount(event.getAmount() * 0.5F);
            }
            if(source.is(DamageTypes.HOT_FLOOR)){event.setCanceled(true);}
        }


        if(source instanceof ExtraDamageSource extra){
            Consumer<LivingIncomingDamageEvent> consumer = extra.getOnLivingIncoming();
            if(consumer != null){consumer.accept(event);}
        }
    }

    public static float lowMagicAbsorb(DamageContainer container, float amount){
        return amount > 0 ? amount * 0.5F : amount;
    }

    public static float plusDefense(DamageContainer container, float amount){
        float before = container.getNewDamage();
        if(amount < before){
            amount = Math.min(amount + before * 0.1F,(before + amount) * 0.5F);
        }
        return amount;
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onLivingDrop(LivingDropsEvent event){
        LivingEntity target = event.getEntity();
        ServerPlayer player = null;
        if (event.getSource().getEntity() instanceof ServerPlayer attacker) {
            player = attacker;
        } else if(target.getKillCredit() instanceof ServerPlayer attacker){
            player = attacker;
        }
        if(player == null){return;}
        if(player.isHolding(stack -> stack.has(AddonComponents.MAGNETIC_ATTRACTION))){
            Iterator<ItemEntity> iterable = event.getDrops().iterator();
            while (iterable.hasNext()){
                ItemEntity itemEntity = iterable.next();
                ItemStack stack = itemEntity.getItem();
                if (!stack.isEmpty() && player.getInventory().add(stack)) {
                    iterable.remove();
                } else {
                    itemEntity.teleportTo(player.getX(), player.getY(), player.getZ());
                }
            }
        }
    }

    @SubscribeEvent
    public static void onEnchantedEntityLootEvent(EnchantedEntityLootEvent event){
        Entity attacker = event.getAttacker();
        if(attacker instanceof LivingEntity living){
            if(event.getEnchantment().is(ModEnchantments.BEHEADING_KEY) && AddonItems.AMETHYST_GOLDEN_RING.get().isEquippedBy(living)){
                event.setEnchantmentLevel(event.getEnchantmentLevel() + 1);
            }
        }

    }

    @SubscribeEvent(priority = EventPriority.HIGH,receiveCanceled = true)
    public static void onLowLivingDamage(LivingDamageEvent.Pre event){
        DamageSource source = event.getSource();
        if(source instanceof ExtraDamageSource extra){
            Consumer<LivingDamageEvent> consumer = extra.getOnLivingDamage();
            if(consumer != null){consumer.accept(event);}
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST,receiveCanceled = true)
    public static void onLowestLivingInComing(LivingIncomingDamageEvent event){
        DamageSource source = event.getSource();
        if(source instanceof ExtraDamageSource extra && extra.isNotBlock()){
            if(event.isCanceled()){event.setCanceled(false);}
            event.setAmount(Math.max(event.getOriginalAmount(), event.getAmount()));
            event.setInvulnerabilityTicks(0);
            for (DamageContainer.Reduction value : DamageContainer.Reduction.values()) {
                event.addReductionModifier(value,((container, reductionIn) -> 0));
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST,receiveCanceled = true)
    public static void onLowestLivingDamage(LivingDamageEvent.Pre event){
        DamageSource source = event.getSource();
        if(source instanceof ExtraDamageSource extra && extra.isNotBlock()){
            event.setNewDamage(Math.max(event.getOriginalDamage(), event.getNewDamage()));
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onLowestLivingBlock(LivingShieldBlockEvent event){
        DamageSource source = event.getDamageSource();
        if(source instanceof ExtraDamageSource extra && extra.isNotBlock()){
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onLowLivingUseTotem(LivingUseTotemEvent event){
        DamageSource source = event.getSource();
        if(source instanceof ExtraDamageSource extra && extra.getOnDeath() == ExtraDamageSource.DeathAction.JUST_DIE){
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event){
        DamageSource source = event.getSource();
        LivingEntity target = event.getEntity();
        if(source instanceof ExtraDamageSource extra && extra.getOnDeath() == ExtraDamageSource.DeathAction.NOT_CAUSE_DEATH){
            target.setHealth(1);
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST,receiveCanceled = true)
    public static void onLowestLivingDeath(LivingDeathEvent event){
        DamageSource source = event.getSource();
        LivingEntity target = event.getEntity();
        if(event.isCanceled() && source instanceof ExtraDamageSource extra && extra.getOnDeath() == ExtraDamageSource.DeathAction.JUST_DIE){
            target.setHealth(0);
            event.setCanceled(false);
        }
    }

    @SubscribeEvent
    public static void onProjectileImpact(ProjectileImpactEvent event){
        if(event.getRayTraceResult() instanceof EntityHitResult result){
            Entity entity = result.getEntity();
            if(event.getProjectile() instanceof AbstractArrow arrow && entity instanceof Player player && StarOfTheSea.isCanBlock(player)){
                event.setCanceled(true);
                arrow.level().playSound(null,arrow, SoundEvents.EXPERIENCE_ORB_PICKUP,arrow.getSoundSource(),0.8F,1);
                if(player.getTicksUsingItem() <= 20 && arrow.getOwner() instanceof LivingEntity attacker && attacker.isAlive()){
                    arrow.setOwner(player);
                    arrow.setDeltaMovement(attacker.getEyePosition().subtract(arrow.position()).normalize().scale(3));
                } else {
                    arrow.setDeltaMovement(arrow.getDeltaMovement().scale(-1));
                }
            }
        }
    }
}
