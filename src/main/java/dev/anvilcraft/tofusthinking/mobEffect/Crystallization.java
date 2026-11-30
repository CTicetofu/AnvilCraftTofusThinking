package dev.anvilcraft.tofusthinking.mobEffect;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.api.state.StateCategory;
import dev.anvilcraft.tofusthinking.api.state.StateInstance;
import dev.anvilcraft.tofusthinking.api.state.StateType;
import dev.anvilcraft.tofusthinking.init.entity.AddonDamageTypes;
import dev.dubhe.anvilcraft.init.item.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.EffectCure;
import net.neoforged.neoforge.common.EffectCures;

import java.util.Map;
import java.util.Set;

public class Crystallization extends StateType {
    public Crystallization() {
        super(AnvilCraftTofusThinking.of("crystallization"), StateCategory.NEUTRAL, 0x9932CC, true);
    }
    static final Map<Holder<Attribute>, AttributeModifier> MAP = Map.of(
            Attributes.ARMOR, new AttributeModifier(AnvilCraftTofusThinking.of("crystallization"), 10, AttributeModifier.Operation.ADD_VALUE),
            Attributes.ARMOR_TOUGHNESS, new AttributeModifier(AnvilCraftTofusThinking.of("crystallization"), 2, AttributeModifier.Operation.ADD_VALUE),
            Attributes.MOVEMENT_SPEED, new AttributeModifier(AnvilCraftTofusThinking.of("crystallization"), -0.2, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
    );
    @Override
    public Map<Holder<Attribute>, AttributeModifier> attributeModifiers(LivingEntity entity, StateInstance instance) {
        return MAP;
    }

    @Override
    public Set<EffectCure> getCure() {
        return EffectCures.DEFAULT_CURES;
    }

    public static final ItemLike[] gems = {Items.EMERALD,ModItems.TOPAZ, ModItems.SAPPHIRE, ModItems.RUBY};

    @Override
    public boolean tick(LivingEntity entity, StateInstance instance) {
        if(entity.tickCount % 20 == 0){
            int level = instance.getAmplifier();
            if(++level > 14){
                level = 0;
                if(entity.hurt(AddonDamageTypes.crystallization(entity.level(), null, null), 8)){
                    entity.spawnAtLocation(gems[entity.getRandom().nextInt(4)].asItem().getDefaultInstance());
                }
            }
            instance.setAmplifier(level);
            return true;
        }
       return false;
    }

}
