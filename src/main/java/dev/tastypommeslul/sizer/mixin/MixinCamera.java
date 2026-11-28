package dev.tastypommeslul.sizer.mixin;

import dev.tastypommeslul.sizer.SizerClient;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class MixinCamera {
    @Shadow protected abstract void setPosition(double x, double y, double z);
    @Shadow public abstract Vec3 position();
    @Shadow private Entity entity;

    @Shadow private float eyeHeight;
    @Shadow private float eyeHeightOld;

    @Inject(method = "alignWithEntity", at = @At("TAIL"))
    private void shiftCamera(float partialTicks, CallbackInfo ci) {
        if (SizerClient.config == null || !SizerClient.config.enabled || !SizerClient.config.camera) return;

        Entity entity = this.entity;
        if (entity == null || entity != Minecraft.getInstance().player) return;

        float scaleY = SizerClient.config.useDifferentValues
                ? SizerClient.config.scaleY
                : SizerClient.config.scale;

        float currentEyeHeight = Mth.lerp(partialTicks, this.eyeHeightOld, this.eyeHeight);

        double shift = currentEyeHeight * (scaleY - 1.0f);

        Vec3 p = this.position();
        this.setPosition(p.x, p.y + shift, p.z);
    }
}
