package dev.anvilcraft.tofusthinking.item.armor;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.init.item.AddonComponents;
import dev.anvilcraft.tofusthinking.util.TooltipUtil;
import dev.dubhe.anvilcraft.api.item.ICapacitorChargeable;
import dev.dubhe.anvilcraft.init.item.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public class BounceBoots extends ArmorItem implements ICapacitorChargeable {
    public static final int MAX_ENERGY = 8000000;
    public static final int NEED = 4000;
    public static final ResourceLocation JUMP = AnvilCraftTofusThinking.of("jump_buffer");
    private final ResourceLocation texture1 = AnvilCraftTofusThinking.of("textures/models/armor/bounce_boots_layer1.png");
    private final ResourceLocation texture2 = AnvilCraftTofusThinking.of("textures/models/armor/bounce_boots_layer2.png");
    public BounceBoots(Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties.durability(type.getDurability(18)).component(AddonComponents.MAX_ENERGY, MAX_ENERGY));
    }

    public BounceBoots(Properties properties){
        this(ArmorMaterials.IRON, Type.BOOTS, properties);
    }

    @Override
    public int getDefense() {
        return 3;
    }

    @Override
    public float getToughness() {
        return 1;
    }

    @Override
    public boolean isValidRepairItem(@NonNull ItemStack toRepair, @NonNull ItemStack repair) {
        return toRepair.is(ModItems.HARDENED_RESIN);
    }

    @Override
    public @NotNull ItemAttributeModifiers getDefaultAttributeModifiers(@NotNull ItemStack stack) {
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
        ResourceLocation resourcelocation = ResourceLocation.withDefaultNamespace("armor." + type.getName());
        builder.add(Attributes.ARMOR,new AttributeModifier(resourcelocation,3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET);
        builder.add(Attributes.ARMOR_TOUGHNESS,new AttributeModifier(resourcelocation,1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET);
        if(stack.getOrDefault(AddonComponents.IS_ACTIVE, false)){
            builder.add(Attributes.JUMP_STRENGTH,new AttributeModifier(JUMP,0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.FEET);
            builder.add(Attributes.GRAVITY,new AttributeModifier(JUMP,0.6, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL), EquipmentSlotGroup.FEET);
        }
        return builder.build();
    }

    @Override
    public ResourceLocation getArmorTexture(@NonNull ItemStack stack, @NonNull Entity entity, @NonNull EquipmentSlot slot, ArmorMaterial.@NonNull Layer layer, boolean innerModel) {
        return innerModel ? texture2 : texture1;
    }

    @Override
    public <T extends LivingEntity> int damageItem(@NonNull ItemStack stack, int amount, @Nullable T entity, @NonNull Consumer<Item> onBroken) {
        int damage = super.damageItem(stack, amount, entity, onBroken);
        if(damage > 1){
            damage = Mth.clamp(damage/8, 1, 16);
        }
        return damage;
    }

    public static int getNeedEnergy(ItemStack stack){
        return stack.getOrDefault(AddonComponents.IS_ACTIVE, false) ? NEED * 8 : NEED;
    }

    @Override
    public boolean overrideOtherStackedOnMe(@NonNull ItemStack stack, @NonNull ItemStack other, @NonNull Slot slot, @NonNull ClickAction action, @NonNull Player player, @NonNull SlotAccess access) {
        if((slot.allowModification(player) || player.getItemBySlot(EquipmentSlot.FEET) == stack) && action == ClickAction.SECONDARY){
            stack.set(AddonComponents.IS_ACTIVE, !stack.getOrDefault(AddonComponents.IS_ACTIVE, false));
            if(player.level().isClientSide){
                player.level().playLocalSound(player, SoundEvents.LEVER_CLICK,player.getSoundSource(),0.8F,1);
            }
            return true;
        }
        return super.overrideOtherStackedOnMe(stack, other, slot, action, player, access);
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void appendHoverText(@NonNull ItemStack stack, @NonNull TooltipContext context, @NonNull List<Component> tooltips, @NonNull TooltipFlag flag) {
        boolean shift = Screen.hasShiftDown();
        tooltips.add(TooltipUtil.getItemEnergyTooltip(stack, shift));
        tooltips.add(Component.translatable("tooltip.anvilcraft_tofus_thing.bounce_boots1").withStyle(ChatFormatting.GRAY));
        tooltips.add(TooltipUtil.getItemNeedEnergy(getNeedEnergy(stack), shift));
        tooltips.add(Component.translatable("tooltip.anvilcraft_tofus_thing.bounce_boots2").withStyle(ChatFormatting.GRAY));
        tooltips.add(Component.translatable("tooltip.anvilcraft_tofus_thinking.right_switch_in_inventory",Component.translatable("tooltip.anvilcraft_tofus_thinking.high_jump_mode").withStyle(stack.getOrDefault(AddonComponents.IS_ACTIVE, false) ? ChatFormatting.AQUA : ChatFormatting.STRIKETHROUGH)).withStyle(ChatFormatting.GRAY));
    }
}
