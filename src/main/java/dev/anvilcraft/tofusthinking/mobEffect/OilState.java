package dev.anvilcraft.tofusthinking.mobEffect;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.api.state.StateCategory;
import dev.anvilcraft.tofusthinking.api.state.StateInstance;
import dev.anvilcraft.tofusthinking.api.state.StateType;
import net.minecraft.world.entity.LivingEntity;

public class OilState extends StateType {
    public OilState() {
        super(AnvilCraftTofusThinking.of("oil"), StateCategory.HARMFUL, 0x6B5B2A, true);
    }

    @Override
    public boolean tick(LivingEntity entity, StateInstance instance) {
        if(entity.tickCount % 20 == 0 && entity.isOnFire()){entity.igniteForSeconds(10);}
        return super.tick(entity, instance);
    }
}
