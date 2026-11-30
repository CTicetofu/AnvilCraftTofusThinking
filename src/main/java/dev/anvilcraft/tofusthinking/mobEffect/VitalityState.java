package dev.anvilcraft.tofusthinking.mobEffect;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.api.state.StateCategory;
import dev.anvilcraft.tofusthinking.api.state.StateType;
import net.neoforged.neoforge.common.EffectCure;
import net.neoforged.neoforge.common.EffectCures;

import java.util.Set;

public class VitalityState extends StateType {
    public VitalityState() {
        super(AnvilCraftTofusThinking.of("vitality"), StateCategory.BENEFICIAL, 0x00FF7F, false);
    }

    @Override
    public Set<EffectCure> getCure() {
        return EffectCures.DEFAULT_CURES;
    }
}
