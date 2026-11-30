package dev.anvilcraft.tofusthinking.entity.projectile;

import dev.anvilcraft.lib.v2.util.DistExecutor;
import dev.anvilcraft.tofusthinking.client.particle.FluidProjectileParticles;
import dev.anvilcraft.tofusthinking.init.AddonDataSerializers;
import dev.anvilcraft.tofusthinking.init.entity.AddonEntities;
import dev.anvilcraft.tofusthinking.item.weapon.ammo.FluidEffect;
import dev.anvilcraft.tofusthinking.item.weapon.ammo.FluidEffects;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class FluidProjectile extends AbstractHitProjectile {
    private static final EntityDataAccessor<FluidStack> DATA_FLUID =
            SynchedEntityData.defineId(FluidProjectile.class, AddonDataSerializers.FLUID_STACK);

    public FluidProjectile(EntityType<? extends FluidProjectile> entityType, Level level) {
        super(entityType, level);
        this.setPierceLevel(1);
    }

    public FluidProjectile(Level level, LivingEntity shooter, FluidStack stack, Vec3 motion) {
        this(AddonEntities.FLUID_PROJECTILE.get(), level);
        this.setOwner(shooter);
        this.setFluid(stack);
        effect = FluidEffects.getEffect(stack);
        gravity = effect.gravity();
        this.setDeltaMovement(motion.scale(effect.speed()));
    }

    private FluidEffect effect = FluidEffects.NONE;
    private float gravity = 0.04F;
    private UUID mainUUID = null;
    private final Set<UUID> hit = new HashSet<>();

    private FluidProjectile getMain(){
        if(mainUUID == null){return this;}
        if(this.level() instanceof ServerLevel serverLevel){
            if(serverLevel.getEntity(mainUUID) instanceof FluidProjectile projectile){
                return projectile;
            }
        }
        return this;
    }

    private Set<UUID> getHit() {
        return getMain().hit;
    }

    public void setMainUUID(FluidProjectile projectile) {
        this.mainUUID = projectile.getUUID();
    }

    @Override
    public boolean hasCustomName() {
        return !this.getFluid().isEmpty();
    }

    @Override
    public @Nullable Component getCustomName() {
        return this.getFluid().isEmpty() ? super.getCustomName() : this.getFluid().getHoverName();
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NonNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_FLUID, FluidStack.EMPTY);
    }

    public FluidStack getFluid() {
        return this.entityData.get(DATA_FLUID).copy();
    }

    public void setFluid(FluidStack fluid) {
        this.entityData.set(DATA_FLUID, fluid.copy());
    }

    @Override
    public void tick() {
        super.tick();
        if(!this.level().isClientSide && this.tickCount > 400){discard();}
        if (this.level().isClientSide && !getFluid().isEmpty()) {
            FluidStack fluid = getFluid().copy();
            DistExecutor.run(Dist.CLIENT, () -> () -> FluidProjectileParticles.spawn(this, fluid));
        }
    }

    @Override
    protected void onHitBlock(@NonNull BlockHitResult result) {
        super.onHitBlock(result);
        destroy();
    }

    @Override
    protected void onHitEntity(@NonNull EntityHitResult result) {
        super.onHitEntity(result);
        if(!this.level().isClientSide){
            Entity entity = result.getEntity();
            if(this.getFluid().isEmpty()){return;}
            hit.add(entity.getUUID());
            if(this.effect == FluidEffects.NONE){this.effect = FluidEffects.getEffect(this.getFluid());}
            if(this.effect.effect().onHit(this, entity)){doPierce();}
        }
    }

    @Override
    protected boolean canHitEntity(@NotNull Entity target) {
        if(target instanceof FluidProjectile){return false;}
        return !getHit().contains(target.getUUID());
    }

    @Override
    protected double getDefaultGravity() {
        return gravity;
    }

    @Override
    public boolean canChangeDimensions(@NonNull Level oldLevel, @NonNull Level newLevel) {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(@NonNull CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.gravity = compound.getFloat("gravity");
        if (compound.contains("fluid")) {
            FluidStack.parse(this.registryAccess(), compound.getCompound("fluid"))
                    .ifPresent(this::setFluid);
        }
    }

    @Override
    protected void addAdditionalSaveData(@NonNull CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putFloat("gravity", this.gravity);
        FluidStack fluid = getFluid();
        if (!fluid.isEmpty()) {
            compound.put("fluid", fluid.save(this.registryAccess()));
        }
    }
}
