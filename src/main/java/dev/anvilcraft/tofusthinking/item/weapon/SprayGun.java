package dev.anvilcraft.tofusthinking.item.weapon;

import dev.anvilcraft.tofusthinking.attachment.magic.CooldownManager;
import dev.anvilcraft.tofusthinking.entity.projectile.FluidProjectile;
import dev.anvilcraft.tofusthinking.init.item.AddonComponents;
import dev.anvilcraft.tofusthinking.item.weapon.ammo.FluidEffects;
import dev.anvilcraft.tofusthinking.util.ItemUtil;
import dev.anvilcraft.tofusthinking.util.TooltipUtil;
import dev.dubhe.anvilcraft.api.item.ICapacitorChargeable;
import dev.dubhe.anvilcraft.item.property.component.StoredItem;
import dev.dubhe.anvilcraft.util.UnitUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class SprayGun extends RightSpellItem implements ICapacitorChargeable {
    public static final String SKILL_ID = "spray";
    public static final int MAX_ENERGY = 16000000;
    public SprayGun(Properties properties) {
        super(properties.component(AddonComponents.MAX_ENERGY, MAX_ENERGY));
    }

    @Override
    public String getSpellId() {
        return SKILL_ID;
    }

    @Override
    public @NonNull UseAnim getUseAnimation(@NonNull ItemStack stack) {
        return UseAnim.CROSSBOW;
    }

    @Override
    public int getCastEnergy(ItemStack stack) {
        return 4000;
    }

    public static ItemStack getInside(ItemStack stack){
        return stack.getOrDefault(AddonComponents.INSIDE_ITEM, new StoredItem(ItemStack.EMPTY)).stored();
    }

    public static void setInside(ItemStack stack, ItemStack inside){
        if(inside.isEmpty()){
            stack.remove(AddonComponents.INSIDE_ITEM);
        } else {
            stack.set(AddonComponents.INSIDE_ITEM, new StoredItem(inside));
        }
    }

    @Override
    public @NonNull InteractionResultHolder<ItemStack> use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);
        if(level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer){
            if(!CooldownManager.isOnCooldown(serverPlayer, this.getSpellId()) && ItemUtil.consumeEnergy(player, stack, this.getCastEnergy(stack))){
                doSpray(serverLevel, player, stack);
                CooldownManager.addCooldownServer(serverPlayer, this.getSpellId(), 10);
            }
        }
        return InteractionResultHolder.fail(stack);
    }

    private static void doSpray(ServerLevel level, Player player, ItemStack stack){
        var pair = FluidEffects.tryGetAvailableFluid(stack);
        if(pair.getSecond() == FluidEffects.NONE){return;}
        FluidStack want = pair.getFirst();
        if(!player.hasInfiniteMaterials()){
            ItemStack inside = getInside(stack).copy();
            if(inside.isEmpty()){return;}
            IFluidHandlerItem fluidHandler = inside.getCapability(Capabilities.FluidHandler.ITEM);
            if(fluidHandler == null){return;}
            FluidStack drain = fluidHandler.drain(pair.getFirst(), IFluidHandler.FluidAction.EXECUTE);
            if(drain.getAmount() < want.getAmount() || !FluidStack.isSameFluid(drain, want)){return;}
            setInside(stack, fluidHandler.getContainer());
        }
        int shootCount = Mth.clamp(EnchantmentHelper.processProjectileCount(level, stack, player, 1), 1, 9);
        float spread = shootCount == 1 ? 0 : EnchantmentHelper.processProjectileSpread(level, stack, player, 0);
        int pierce = Math.max(0, EnchantmentHelper.getPiercingCount(level, stack, stack)) + 1;
        Vec3 startPoint = player.getEyePosition().subtract(0,0.1F,0);
        float startYRot = (shootCount - 1) * 0.5F * spread;
        FluidProjectile startProjectile = null;
        for (int i = 0; i < shootCount; i++) {
            Vec3 vec3 = player.getUpVector(1.0F);
            Quaternionf quaternionf = (new Quaternionf()).setAngleAxis((startYRot - i * spread) * Mth.DEG_TO_RAD, vec3.x, vec3.y, vec3.z);
            Vec3 vec31 = player.getViewVector(1.0F);
            Vector3f vector3f = vec31.toVector3f().rotate(quaternionf);
            Vec3 forward = new Vec3(vector3f);
            FluidProjectile projectile = new FluidProjectile(level, player, want, forward);
            projectile.setPos(startPoint.add(forward.scale(0.1F)));
            projectile.setPierceLevel(projectile.getPierceLevel() + pierce);
            level.addFreshEntity(projectile);
            if(startProjectile == null){
                startProjectile = projectile;
            } else {
                projectile.setMainUUID(startProjectile);
            }
        }

        if(!player.isSilent()){
            level.playSound(null,player.getX(),player.getY(),player.getZ(), SoundEvents.LAVA_POP,player.getSoundSource(),0.8F,0.8F);
        }
    }

    @Override
    public boolean overrideOtherStackedOnMe(@NonNull ItemStack stack, @NonNull ItemStack other, @NonNull Slot slot, @NonNull ClickAction action, @NonNull Player player, @NonNull SlotAccess access) {
        if(!stack.isEmpty() && slot.allowModification(player) && action == ClickAction.SECONDARY && other == player.containerMenu.getCarried()){
            boolean swap = false;
            ItemStack inside = getInside(stack);
            if(other.isEmpty() && !inside.isEmpty()){
                player.containerMenu.setCarried(inside);
                setInside(stack, ItemStack.EMPTY);
                swap = true;
            } else if(!other.isEmpty() && inside.isEmpty() && !other.has(AddonComponents.INSIDE_ITEM)){
                ItemStack copy = other.copy();
                if(copy.getCapability(Capabilities.FluidHandler.ITEM) != null){
                    setInside(stack, copy.copyWithCount(1));
                    copy.shrink(1);
                    player.containerMenu.setCarried(copy);
                    swap = true;
                }
            }
            if(swap){
                if(player.level().isClientSide){
                    player.level().playLocalSound(player, SoundEvents.LEVER_CLICK,player.getSoundSource(),1,1);
                }
                return true;
            }
        }
        return super.overrideOtherStackedOnMe(stack, other, slot, action, player, access);
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltips, @NotNull TooltipFlag flag) {
        tooltips.add(Component.translatable("tooltip.anvilcraft_tofus_thinking.spray_gun").withStyle(ChatFormatting.GREEN));
        boolean shift = Screen.hasShiftDown();
        tooltips.add(TooltipUtil.getItemEnergyTooltip(stack, shift));
        tooltips.add(TooltipUtil.getItemNeedEnergy(this.getCastEnergy(stack), shift));
        ItemStack inside = getInside(stack);
        if(inside.isEmpty()){return;}
        IFluidHandlerItem fluidHandler = inside.getCapability(Capabilities.FluidHandler.ITEM);
        var pair = FluidEffects.tryGetAvailableFluid(stack);
        FluidStack drain = pair.getFirst();
        if(!pair.getFirst().isEmpty()){
            MutableComponent fluidInfo = drain.getHoverName().plainCopy().append(" ").append(UnitUtil.fluidUnit(drain.getAmount(), shift)).withStyle(ChatFormatting.GRAY);
            tooltips.add(Component.translatable("tooltip.anvilcraft_tofus_thinking.spray_gun_consume",fluidInfo).withStyle(ChatFormatting.YELLOW));
            tooltips.add(Component.translatable("tooltip.anvilcraft_tofus_thinking.fluid_effect_" + pair.getSecond().name()).withStyle(ChatFormatting.AQUA));
        } else {
            tooltips.add(Component.translatable("tooltip.anvilcraft_tofus_thinking.fluid_effect_none").withStyle(ChatFormatting.AQUA));
        }
        tooltips.add(Component.empty().append(CommonComponents.SPACE).append(inside.getDisplayName()));
        if(!shift){
            tooltips.add(TooltipUtil.HOLD_SHIFT_FOR_MORE.copy());
            return;
        }
        if(fluidHandler != null){
            int kind = Math.min(fluidHandler.getTanks(), 32);
            int displayed = 0;
            int sum = 0;
            for (int i = 0; i < kind; i++) {
                FluidStack fluid = fluidHandler.getFluidInTank(i);
                if(fluid.isEmpty()){continue;}
                sum++;
                if(displayed >= 4){continue;}
                tooltips.add(fluid.getHoverName().plainCopy().append(" ").append(UnitUtil.fluidUnit(fluid.getAmount(), false)).withStyle(ChatFormatting.GRAY));
                displayed++;
            }
            if(sum - displayed > 0){
                tooltips.add(Component.translatable("tooltip.anvilcraft_tofus_thinking.and_more", sum - displayed).withStyle(ChatFormatting.GRAY));
            }
        }
    }

}
