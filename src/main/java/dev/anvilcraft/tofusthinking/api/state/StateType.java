package dev.anvilcraft.tofusthinking.api.state;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.setup.CommonSetup;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.neoforged.neoforge.common.EffectCure;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

public abstract class StateType {
    private final ResourceLocation id;
    private final StateCategory category;
    private final int color;
    private final boolean tickable;

    protected StateType(ResourceLocation id, StateCategory category, int color, boolean tickable) {
        if(CommonSetup.isFinished()){
            throw new RuntimeException("You cant add new state when load completed!");
        }
        this.id = id;
        this.category = category == null ? StateCategory.NEUTRAL : category;
        this.color = color;
        this.tickable = tickable;
    }

    public static ResourceLocation id(String path) {
        return AnvilCraftTofusThinking.of(path);
    }

    public final ResourceLocation id() {
        return id;
    }

    public final StateCategory category() {
        return category;
    }

    public final int color() {
        return color;
    }

    public final boolean tickable() {
        return tickable;
    }

    public Set<EffectCure> getCure(){return Set.of();}

    public ResourceLocation attributeModifierId(String suffix) {
        return ResourceLocation.fromNamespaceAndPath(id.getNamespace(), id.getPath() + "." + suffix);
    }

    public Map<Holder<Attribute>, AttributeModifier> attributeModifiers(LivingEntity entity, StateInstance instance) {
        return Collections.emptyMap();
    }

    public void onApply(LivingEntity entity, StateInstance instance, @Nullable StateInstance previous) {
        removeAttributes(entity);
        applyAttributes(entity, instance);
    }

    public void onRemove(LivingEntity entity, StateInstance instance, StateRemoveReason reason) {
        removeAttributes(entity);
    }

    public boolean tick(LivingEntity entity, StateInstance instance) {
        return false;
    }

    @Nullable
    public ParticleOptions particle(LivingEntity entity, StateInstance instance) {
        return null;
    }

    public int particleInterval(StateInstance instance) {
        return 15;
    }

    public final void applyAttributes(LivingEntity entity, StateInstance instance) {
        Map<Holder<Attribute>, AttributeModifier> modifiers = attributeModifiers(entity, instance);
        if (modifiers.isEmpty()) return;
        for (Map.Entry<Holder<Attribute>, AttributeModifier> entry : modifiers.entrySet()) {
            AttributeInstance attr = entity.getAttribute(entry.getKey());
            if (attr == null) continue;
            AttributeModifier modifier = entry.getValue();
            attr.removeModifier(modifier.id());
            attr.addPermanentModifier(modifier);
        }
    }

    public final void removeAttributes(LivingEntity entity) {
        Map<Holder<Attribute>, AttributeModifier> modifiers = attributeModifiers(entity, dummyInstance());
        if (modifiers.isEmpty()) return;
        for (Map.Entry<Holder<Attribute>, AttributeModifier> entry : modifiers.entrySet()) {
            AttributeInstance attr = entity.getAttribute(entry.getKey());
            if (attr == null) continue;
            attr.removeModifier(entry.getValue().id());
        }
    }

    protected StateInstance dummyInstance() {
        return new StateInstance(this, 0, 1, false);
    }

    protected String getOrCreateDescriptionId() {
        return "mob_state." + this.id.getNamespace() + "." + id.getPath();
    }

    public String getDescriptionId() {
        return this.getOrCreateDescriptionId();
    }
}
