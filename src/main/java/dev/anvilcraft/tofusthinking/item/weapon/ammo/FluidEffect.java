package dev.anvilcraft.tofusthinking.item.weapon.ammo;

import dev.anvilcraft.tofusthinking.entity.projectile.FluidProjectile;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

public record FluidEffect(String name, int amount, float speed, float gravity, OnHitEffect effect) {

    public static FluidEffectBuilder builder(String name){
        return new FluidEffectBuilder(name);
    }

    public static class FluidEffectBuilder{
        private final String name;
        private int amount = 10;
        private float speed = 2;
        private float gravity = 0.02F;
        private OnHitEffect effect = OnHitEffect.DEFAULT;

        public FluidEffectBuilder(String name) {
            this.name = name;
        }

        public FluidEffectBuilder amount(int amount){
            this.amount = amount;
            return this;
        }

        public FluidEffectBuilder speed(float speed){
            this.speed = speed;
            return this;
        }

        public FluidEffectBuilder gravity(float gravity){
            this.gravity = gravity;
            return this;
        }

        public FluidEffectBuilder effect(@NotNull OnHitEffect effect){
            this.effect = effect;
            return this;
        }

        public FluidEffect build(){
            return new FluidEffect(name, amount, speed, gravity, effect);
        }
    }

    @FunctionalInterface
    public interface OnHitEffect{
        OnHitEffect DEFAULT = (projectile, target) -> true;

        boolean onHit(FluidProjectile projectile, Entity target);
    }
}
