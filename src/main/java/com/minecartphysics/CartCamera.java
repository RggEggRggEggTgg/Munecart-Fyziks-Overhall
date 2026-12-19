package com.minecartphysics;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class CartCamera implements ClientModInitializer {
    private AbstractMinecartEntity lastCart;
    private float lastHeading;
    private float pendingTurn;
    private boolean hasHeading;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.world == null
                    || !client.options.getPerspective().isFirstPerson()
                    || !(client.player.getVehicle() instanceof AbstractMinecartEntity cart)) {
                lastCart = null;
                hasHeading = false;
                pendingTurn = 0;
                return;
            }
            if (cart != lastCart) {
                lastCart = cart;
                hasHeading = false;
                pendingTurn = 0;
            }
            Vec3d velocity = cart.getVelocity();
            if (velocity.horizontalLengthSquared() > 0.0004) {
                float heading = (float)Math.toDegrees(Math.atan2(-velocity.x, velocity.z));
                if (hasHeading) {
                    pendingTurn += MathHelper.wrapDegrees(heading - lastHeading);
                }
                lastHeading = heading;
                hasHeading = true;
            }
            float turn = MathHelper.clamp(pendingTurn * 0.18f, -12f, 12f);
            pendingTurn -= turn;
            client.player.setYaw(client.player.getYaw() + turn);
        });
    }
}
