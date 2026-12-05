package dev.anvilcraft.tofusthinking.mobEffect;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.api.state.StateCategory;
import dev.anvilcraft.tofusthinking.api.state.StateInstance;
import dev.anvilcraft.tofusthinking.api.state.StateType;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.common.EffectCure;
import net.neoforged.neoforge.common.EffectCures;

import java.util.Map;
import java.util.Set;

public class Solidify extends StateType {
    public Solidify() {
        super(AnvilCraftTofusThinking.of("solidify"), StateCategory.NEUTRAL, 0x9932CC, false);
    }

    @Override
    public Set<EffectCure> getCure() {
        return EffectCures.DEFAULT_CURES;
    }

    static final Map<Holder<Attribute>, AttributeModifier> MAP = Map.of(
            Attributes.ARMOR, new AttributeModifier(AnvilCraftTofusThinking.of("crystallization"), 4, AttributeModifier.Operation.ADD_VALUE),
            Attributes.MOVEMENT_SPEED, new AttributeModifier(AnvilCraftTofusThinking.of("solidify"), -0.1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
    );

    @Override
    public Map<Holder<Attribute>, AttributeModifier> attributeModifiers(LivingEntity entity, StateInstance instance) {
        return MAP;
    }
}
