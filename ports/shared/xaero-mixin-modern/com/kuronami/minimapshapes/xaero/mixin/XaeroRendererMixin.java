package com.kuronami.minimapshapes.xaero.mixin;

import com.kuronami.minimapshapes.ClientShapes;
import com.kuronami.minimapshapes.ShapeSettings;
import com.kuronami.minimapshapes.xaero.XaeroViewport;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** SHAPE is stored into local 20 in Xaero 1.21.11 / 26.x renderMinimap (both Fabric and NeoForge). */
@Mixin(targets = "xaero.common.minimap.render.MinimapRenderer", remap = false)
public abstract class XaeroRendererMixin {
    @ModifyVariable(method = "renderMinimap", at = @At("STORE"), index = 20,
            require = 1, remap = false)
    private int minimapshapes$useCirclePipeline(int original) {
        if (!ClientShapes.xaeroAvailable() || !ShapeSettings.get(ClientShapes.XAERO).isCustom()) return original;
        XaeroViewport.update();
        return 1;
    }
}
