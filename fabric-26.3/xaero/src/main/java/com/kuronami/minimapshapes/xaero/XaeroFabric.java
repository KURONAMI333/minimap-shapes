package com.kuronami.minimapshapes.xaero;

import com.kuronami.minimapshapes.ClientShapes;
import com.kuronami.minimapshapes.Shape;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public final class XaeroFabric implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("minimapshapes_xaero", "xaero"));

    @Override
    public void onInitializeClient() {
        ClientShapes.register(ClientShapes.XAERO,
                new Shape[]{Shape.STANDARD, Shape.ROUNDED_SQUARE, Shape.HEXAGON, Shape.OCTAGON,
                        Shape.HORIZONTAL_RECTANGLE, Shape.VERTICAL_RECTANGLE}, shape -> true);
        KeyMapping open = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.minimapshapes_xaero.open", InputConstants.Type.KEYBOARD,
                InputConstants.KEY_K, CATEGORY));
        ClientTickEvents.END_CLIENT_TICK.register(client -> ClientShapes.tick(ClientShapes.XAERO, open));
    }
}
