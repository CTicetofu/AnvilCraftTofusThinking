package dev.anvilcraft.tofusthinking.item.armor;

import com.google.common.base.Suppliers;
import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.init.item.AddonItems;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class ConcreteArmor extends ArmorItem {
    private static final ResourceLocation texture1 = AnvilCraftTofusThinking.of("textures/models/armor/concrete_layer_1.png");
    private static final ResourceLocation texture2 = AnvilCraftTofusThinking.of("textures/models/armor/concrete_layer_2.png");

    public static final Holder<ArmorMaterial> CONCRETE;


    public ConcreteArmor(Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties.durability(type.getDurability(20)));
        this.modifiers = Suppliers.memoize(() -> {
            int i = material.value().getDefense(type);
            float f = material.value().toughness();
            ItemAttributeModifiers.Builder itemattributemodifiers$builder = ItemAttributeModifiers.builder();
            EquipmentSlotGroup equipmentslotgroup = EquipmentSlotGroup.bySlot(type.getSlot());
            ResourceLocation resourcelocation = ResourceLocation.withDefaultNamespace("armor." + type.getName());
            itemattributemodifiers$builder.add(Attributes.ARMOR, new AttributeModifier(resourcelocation, i, AttributeModifier.Operation.ADD_VALUE), equipmentslotgroup);
            itemattributemodifiers$builder.add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(resourcelocation, f, AttributeModifier.Operation.ADD_VALUE), equipmentslotgroup);
            itemattributemodifiers$builder.add(Attributes.MOVEMENT_SPEED, new AttributeModifier(resourcelocation, -0.1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), equipmentslotgroup);
            float f1 = material.value().knockbackResistance();
            if (f1 > 0.0F) {
                itemattributemodifiers$builder.add(Attributes.KNOCKBACK_RESISTANCE, new AttributeModifier(resourcelocation, f1, AttributeModifier.Operation.ADD_VALUE), equipmentslotgroup);
            }

            return itemattributemodifiers$builder.build();
        });
    }

    public ConcreteArmor(Properties properties, Type type){
        this(CONCRETE, type, properties);
    }
    private final Supplier<ItemAttributeModifiers> modifiers;
    @Override
    public boolean isValidRepairItem(@NonNull ItemStack toRepair, @NonNull ItemStack repair) {
        return repair.is(Tags.Items.CONCRETES);
    }

    @Override
    public @NotNull ItemAttributeModifiers getDefaultAttributeModifiers(@NotNull ItemStack stack) {
        return modifiers.get();
    }

    @Override
    public ResourceLocation getArmorTexture(@NonNull ItemStack stack, @NonNull Entity entity, @NonNull EquipmentSlot slot, ArmorMaterial.@NonNull Layer layer, boolean innerModel) {
        return innerModel ? texture2 : texture1;
    }

    public static Item getItemForSlot(EquipmentSlot slot){
        return switch (slot){
            case FEET -> AddonItems.CONCRETE_BOOTS.get();
            case LEGS -> AddonItems.CONCRETE_LEGGINGS.get();
            case CHEST -> AddonItems.CONCRETE_CHESTPLATE.get();
            case HEAD -> AddonItems.CONCRETE_HELMET.get();
            default -> Items.AIR;
        };
    }

    static {
        EnumMap<ArmorItem.Type, Integer> enummap = new EnumMap<>(ArmorItem.Type.class);
        enummap.put(Type.BOOTS, 3);
        enummap.put(Type.LEGGINGS, 6);
        enummap.put(Type.CHESTPLATE, 7);
        enummap.put(Type.HELMET, 3);
        enummap.put(Type.BODY, 6);
        CONCRETE = Registry.registerForHolder(
                BuiltInRegistries.ARMOR_MATERIAL,
                AnvilCraftTofusThinking.of("concrete"),
                new ArmorMaterial(enummap,
                        20,
                        SoundEvents.ARMOR_EQUIP_DIAMOND,
                        () -> Ingredient.of(Tags.Items.CONCRETES),
                        List.of(new ArmorMaterial.Layer(AnvilCraftTofusThinking.of("concrete"), "", true)),
                        1,
                        0.1F)
        );
    }
}
