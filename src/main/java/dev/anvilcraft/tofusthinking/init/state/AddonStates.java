package dev.anvilcraft.tofusthinking.init.state;

import dev.anvilcraft.tofusthinking.api.state.StateType;
import dev.anvilcraft.tofusthinking.api.state.StateTypes;
import dev.anvilcraft.tofusthinking.mobEffect.Crystallization;
import dev.anvilcraft.tofusthinking.mobEffect.OilState;
import dev.anvilcraft.tofusthinking.mobEffect.Solidify;
import dev.anvilcraft.tofusthinking.mobEffect.VitalityState;

public final class AddonStates {
    public static final StateType OIL = StateTypes.register(new OilState());
    public static final StateType VITALITY = StateTypes.register(new VitalityState());
    public static final StateType CRYSTALLIZATION = StateTypes.register(new Crystallization());
    public static final StateType SOLIDIFY = StateTypes.register(new Solidify());

    public static void init() {
    }
}
