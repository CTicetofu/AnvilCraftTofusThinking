package dev.anvilcraft.tofusthinking.attachment.state;

import dev.anvilcraft.tofusthinking.api.state.StateInstance;
import dev.anvilcraft.tofusthinking.api.state.StateRemoveReason;
import dev.anvilcraft.tofusthinking.api.state.StateType;
import dev.anvilcraft.tofusthinking.api.state.StateTypes;
import dev.anvilcraft.tofusthinking.init.AddonAttachments;
import dev.anvilcraft.tofusthinking.network.toClient.StateParticlePacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.FastColor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.neoforged.neoforge.common.EffectCure;

import javax.annotation.Nullable;
import java.util.*;

public final class StateManager {
    private StateManager() {
    }

    public static Map<ResourceLocation, StateInstance> getStates(LivingEntity entity) {
        return entity.getData(AddonAttachments.STATES);
    }

    @Nullable
    public static StateInstance getState(LivingEntity entity, ResourceLocation id) {
        return getStates(entity).get(id);
    }

    public static boolean hasState(LivingEntity entity, ResourceLocation id) {
        return getStates(entity).containsKey(id);
    }

    public static void addState(LivingEntity entity, StateInstance instance) {
        if (entity.level().isClientSide) return;
        Map<ResourceLocation, StateInstance> current = new HashMap<>(getStates(entity));
        ResourceLocation id = instance.getId();
        StateInstance old = current.get(id);
        StateInstance incoming = instance.copy();

        if (old != null) {
            if (incoming.getAmplifier() < old.getAmplifier()) {
                return;
            } else if (old.isInfinite()) {
                return;
            } else if (!incoming.isInfinite() && incoming.getDuration() <= old.getDuration()) {
                return;
            }
        }

        current.put(id, incoming);
        entity.setData(AddonAttachments.STATES, current);

        StateType type = StateTypes.get(id);
        if (type != null) {
            type.onApply(entity, incoming, old);
        }
    }

    public static void removeState(LivingEntity entity, ResourceLocation id) {
        removeState(entity, id, StateRemoveReason.REMOVED);
    }

    public static void cureState(LivingEntity entity, EffectCure cure) {
        if (entity.level().isClientSide) return;
        Map<ResourceLocation, StateInstance> current = new HashMap<>(getStates(entity));
        if (current.isEmpty()) return;
        Iterator<Map.Entry<ResourceLocation, StateInstance>> iterator = current.entrySet().iterator();
        while (iterator.hasNext()){
            Map.Entry<ResourceLocation, StateInstance> entry = iterator.next();
            StateType type = StateTypes.get(entry.getKey());
            if (type != null && type.getCure().contains(cure)) {
                type.onRemove(entity, entry.getValue(), StateRemoveReason.REMOVED);
                iterator.remove();
            }
        }
        entity.setData(AddonAttachments.STATES, current);
    }

    public static void removeState(LivingEntity entity, ResourceLocation id, StateRemoveReason reason) {
        if (entity.level().isClientSide) return;
        Map<ResourceLocation, StateInstance> current = new HashMap<>(getStates(entity));
        StateInstance removed = current.remove(id);
        if (removed == null) return;
        entity.setData(AddonAttachments.STATES, current);
        StateType type = StateTypes.get(id);
        if (type != null) {
            type.onRemove(entity, removed, reason);
        } else {
            cleanupUnknownAttributes(entity, id);
        }
    }

    public static void clearAll(LivingEntity entity, StateRemoveReason reason) {
        clearStates(entity, reason);
    }

    public static boolean clearStates(LivingEntity entity) {
        return clearStates(entity, StateRemoveReason.REMOVED);
    }

    public static boolean clearStates(LivingEntity entity, StateRemoveReason reason) {
        if (entity.level().isClientSide) return false;
        Map<ResourceLocation, StateInstance> current = new HashMap<>(getStates(entity));
        if (current.isEmpty()) return false;
        for (Map.Entry<ResourceLocation, StateInstance> entry : current.entrySet()) {
            StateType type = StateTypes.get(entry.getKey());
            if (type != null) {
                type.onRemove(entity, entry.getValue(), reason);
            } else {
                cleanupUnknownAttributes(entity, entry.getKey());
            }
        }
        entity.setData(AddonAttachments.STATES, new HashMap<>());
        return true;
    }

    public static void tick(LivingEntity entity) {
        if (entity.level().isClientSide || !entity.isAlive() || !entity.hasData(AddonAttachments.STATES)) return;
        Map<ResourceLocation, StateInstance> current = getStates(entity);
        if (current.isEmpty()) return;

        Map<ResourceLocation, StateInstance> updated = new HashMap<>(current);
        boolean changed = false;
        int visibleCount = 0;
        int colorR = 0;
        int colorG = 0;
        int colorB = 0;
        int colorWeight = 0;
        int particleInterval = Integer.MAX_VALUE;

        Iterator<Map.Entry<ResourceLocation, StateInstance>> it = updated.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<ResourceLocation, StateInstance> entry = it.next();
            ResourceLocation id = entry.getKey();
            StateInstance state = entry.getValue();
            StateType type = StateTypes.get(id);

            if (type != null && type.tickable()) {
                if (type.tick(entity, state)) {
                    changed = true;
                }
            }

            if (!state.tick()) {
                it.remove();
                changed = true;
                if (type != null) {
                    type.onRemove(entity, state, StateRemoveReason.EXPIRED);
                } else {
                    cleanupUnknownAttributes(entity, id);
                }
                continue;
            }

            if (state.isVisible()) {
                visibleCount++;
                int color = type != null ? type.color() : (0x7F3FBF ^ (id.hashCode() & 0xFFFFFF));
                int weight = state.getAmplifier() + 1;
                colorR += weight * FastColor.ARGB32.red(color);
                colorG += weight * FastColor.ARGB32.green(color);
                colorB += weight * FastColor.ARGB32.blue(color);
                colorWeight += weight;
                if (type != null) {
                    particleInterval = Math.clamp(type.particleInterval(state), 1, particleInterval);
                } else {
                    particleInterval = Math.min(particleInterval, 20);
                }
            }
        }

        if (changed) {
            entity.setData(AddonAttachments.STATES, updated);
        }

        if (visibleCount > 0) {
            spawnMixedParticle(entity, particleInterval, colorR / colorWeight, colorG / colorWeight, colorB / colorWeight);
        }
    }

    private static void spawnMixedParticle(LivingEntity entity, int interval, int r, int g, int b) {
        if (!(entity.level() instanceof ServerLevel level)) return;
        if (entity.tickCount % Math.max(1, interval) != 0) return;
        int color = 0xFF000000 | FastColor.ARGB32.color(r, g, b);
        StateParticlePacket packet = new StateParticlePacket(entity.getId(), color);
        level.getChunkSource().broadcastAndSend(entity, packet);
    }

    public static void syncAll(ServerPlayer player) {
        player.syncData(AddonAttachments.STATES);
    }

    public static void clearAllOnDeath(LivingEntity entity) {
        clearStates(entity, StateRemoveReason.DEATH);
    }

    private static void cleanupUnknownAttributes(LivingEntity entity, ResourceLocation id) {
        String prefix = id.getNamespace() + ":" + id.getPath() + ".";
        entity.getAttributes().getSyncableAttributes().forEach(attr -> attr.getModifiers().stream()
                .map(AttributeModifier::id)
                .filter(mid -> mid.toString().startsWith(prefix))
                .toList()
                .forEach(attr::removeModifier));
    }
}
