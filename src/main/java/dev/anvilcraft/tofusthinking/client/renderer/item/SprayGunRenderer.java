package dev.anvilcraft.tofusthinking.client.renderer.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.anvilcraft.tofusthinking.client.event.ClientManageHandler;
import dev.anvilcraft.tofusthinking.init.item.AddonItems;
import dev.anvilcraft.tofusthinking.item.weapon.SprayGun;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class SprayGunRenderer extends BlockEntityWithoutLevelRenderer {
    public SprayGunRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    public static final IClientItemExtensions SPRAY_GUN_EXTENSION = new IClientItemExtensions() {
        private final BlockEntityWithoutLevelRenderer renderer = new SprayGunRenderer();
        @Override
        public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
            return renderer;
        }

        @Override
        public HumanoidModel.ArmPose getArmPose(@NotNull LivingEntity entityLiving, @NotNull InteractionHand hand, ItemStack itemStack) {
            if (itemStack.is(AddonItems.SPRAY_GUN) && !SprayGun.getInside(itemStack).isEmpty()) {
                return HumanoidModel.ArmPose.CROSSBOW_HOLD;
            }
            return null;
        }
    };

    @Override
    public void renderByItem(@NonNull ItemStack stack, @NonNull ItemDisplayContext displayContext, PoseStack poseStack, @NonNull MultiBufferSource buffer, int light, int overlay) {
        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        poseStack.pushPose();
        BakedModel models = itemRenderer.getItemModelShaper().getItemModel(stack);
        for (var model : models.getRenderPasses(stack, true)) {
            for (var rendertype : model.getRenderTypes(stack, true)) {
                VertexConsumer vertexconsumer = ItemRenderer.getFoilBufferDirect(buffer, rendertype, true, stack.hasFoil());
                itemRenderer.renderModelLists(model, stack, light, overlay, poseStack, vertexconsumer);
            }
        }
        poseStack.popPose();
        ItemStack inside = SprayGun.getInside(stack);
        if(inside.isEmpty()){return;}
        poseStack.pushPose();
        poseStack.translate(0.5F,0.65F,0.95);
        poseStack.mulPose(Axis.XP.rotationDegrees(90));
        if(inside.getItem() instanceof BlockItem){
            poseStack.mulPose(Axis.YP.rotationDegrees(-90));
            poseStack.translate(0F,0.005F,0);
            poseStack.scale(0.99F,0.99F,0.99F);
            itemRenderer.renderStatic(inside,ItemDisplayContext.FIXED, light, overlay, poseStack, buffer, null, 0);
        } else {
            int angle = ClientManageHandler.TICK_COUNT % 90 * 4;
            poseStack.scale(0.5F,0.5F,0.5F);
            poseStack.mulPose(Axis.YP.rotationDegrees(angle));
            itemRenderer.renderStatic(inside,ItemDisplayContext.FIXED, light, overlay, poseStack, buffer, null, 0);
        }

        poseStack.popPose();
    }
}
