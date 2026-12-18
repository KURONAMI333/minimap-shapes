package com.kuronami.minimapshapes.xaero.mixin;

import com.kuronami.minimapshapes.ClientShapes;
import com.kuronami.minimapshapes.Shape;
import com.kuronami.minimapshapes.ShapeSettings;
import com.kuronami.minimapshapes.xaero.XaeroShapeDraw;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Desc;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Both FBO and safe rendering finish with the same texture and frame helpers. */
@Mixin(targets = "xaero.common.minimap.render.MinimapRendererHelper", remap = false)
public abstract class XaeroHelperMixin {
    // @Desc uses class literals: Fabric remaps PoseStack and RenderSetup through the refmap.
    // Inject at HEAD and take over the whole draw so the host pipeline is chosen in XaeroShapeDraw.
    @Inject(target = @Desc(value = "drawTexturedElipseInsideRectangle", args = {
            PoseStack.class, double.class, int.class, float.class, float.class,
            int.class, int.class, float.class, float.class, float.class,
            RenderSetup.TextureAndSampler.class, boolean.class}),
            at = @At("HEAD"), cancellable = true, require = 1, remap = false)
    private void minimapshapes$fill(PoseStack pose, double startAngle, int segments,
                                    float x, float y, int textureX, int textureY,
                                    float diameter, float textureHeight, float widthFactor,
                                    RenderSetup.TextureAndSampler tas, boolean premultiplied,
                                    CallbackInfo callback) {
        Shape shape = ShapeSettings.get(ClientShapes.XAERO);
        if (!ClientShapes.xaeroAvailable() || !shape.isCustom()) return;
        XaeroShapeDraw.fill(shape, pose, startAngle, segments, x, y,
                textureX, textureY, diameter, textureHeight, widthFactor, tas, premultiplied);
        callback.cancel();
    }

    @Inject(target = @Desc(value = "drawTexturedElipseInsideRectangleFrame", args = {
            PoseStack.class, boolean.class, boolean.class, double.class, int.class, int.class, int.class,
            float.class, float.class, float.class, int.class, int.class, float.class, float.class,
            float.class, int.class, float.class, RenderSetup.TextureAndSampler.class}),
            at = @At("HEAD"), cancellable = true, require = 1, remap = false)
    private void minimapshapes$frame(PoseStack pose, boolean resetTexture, boolean reverseTexture,
                                     double startAngle, int start, int end, int segments,
                                     float thickness, float x, float y,
                                     int textureX, int textureY, float diameter,
                                     float textureRepeat, float textureHeight,
                                     int seamWidth, float widthFactor,
                                     RenderSetup.TextureAndSampler tas,
                                     CallbackInfo callback) {
        Shape shape = ShapeSettings.get(ClientShapes.XAERO);
        if (!ClientShapes.xaeroAvailable() || !shape.isCustom()) return;
        XaeroShapeDraw.frame(shape, pose, resetTexture, reverseTexture, startAngle, start, end, segments,
                thickness, x, y, textureX, textureY, diameter,
                textureRepeat, textureHeight, seamWidth, widthFactor, tas);
        callback.cancel();
    }
}
