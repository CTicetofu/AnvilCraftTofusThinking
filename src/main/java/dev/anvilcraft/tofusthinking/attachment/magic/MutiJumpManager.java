package dev.anvilcraft.tofusthinking.attachment.magic;

import dev.anvilcraft.tofusthinking.init.AddonAttachments;
import dev.anvilcraft.tofusthinking.init.item.AddonComponents;
import dev.anvilcraft.tofusthinking.init.item.AddonItems;
import dev.anvilcraft.tofusthinking.item.armor.BounceBoots;
import dev.anvilcraft.tofusthinking.util.ItemUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class MutiJumpManager {
    public static int getLeftCount(Player player){
        return player.getData(AddonAttachments.MUTI_JUMP);
    }

    public static int getMaxJumps(Player player){
        int max = 0;
        ItemStack boots = player.getItemBySlot(EquipmentSlot.FEET);
        if(boots.is(AddonItems.BOUNCE_BOOTS) && ItemUtil.hasEnoughEnergy(boots, BounceBoots.getNeedEnergy(boots))){max += 2;}
        max += boots.getOrDefault(AddonComponents.MAX_JUMP, 0);
        return max;
    }

    public static void mutiJump(Player player){
        float f = (float) (player.getAttributeValue(Attributes.JUMP_STRENGTH) + player.getJumpBoostPower());
        if (!(f <= 1.0E-5F)) {
            ItemStack boots = player.getItemBySlot(EquipmentSlot.FEET);
            if(boots.is(AddonItems.BOUNCE_BOOTS)){
                ItemUtil.consumeEnergy(player, boots, BounceBoots.getNeedEnergy(boots));
            }
            float rate = 1.3F;
            Vec3 vec3 = player.getDeltaMovement();
            player.setDeltaMovement(vec3.x * rate, f * 1.4F, vec3.z * rate);
            if (player.isSprinting()) {
                float f1 = player.getYRot() * (float) (Math.PI / 180.0);
                player.addDeltaMovement(new Vec3((double)(-Mth.sin(f1)) * 0.45, 0.0, (double)Mth.cos(f1) * 0.45));
            }
            player.hasImpulse = true;
            net.neoforged.neoforge.common.CommonHooks.onLivingJump(player);
        }
    }
}
