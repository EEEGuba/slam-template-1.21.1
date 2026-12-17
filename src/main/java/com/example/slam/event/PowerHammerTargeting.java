package com.example.slam.event;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class PowerHammerTargeting {

    public static HitResult getFirstHit(Player player, double range) {

        Vec3 start = player.getEyePosition();
        Vec3 direction = player.getLookAngle().normalize();
        Vec3 end = start.add(direction.scale(range));

        BlockHitResult blockHit = player.level().clip(
                new ClipContext(
                        start,
                        end,
                        ClipContext.Block.OUTLINE,
                        ClipContext.Fluid.NONE,
                        player
                )
        );

        AABB searchBox = player.getBoundingBox()
                .expandTowards(end.subtract(start))
                .inflate(1.0D);

        EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
                player,
                start,
                end,
                searchBox,
                entity -> entity != player
                        && entity.isAlive()
                        && entity.isPickable()
                        && !entity.isSpectator(),
                range * range
        );
        if (entityHit == null) {
            return blockHit;
        }
        if (blockHit.getType() == HitResult.Type.MISS) {
            return entityHit;
        }
        double blockDistance = start.distanceToSqr(
                blockHit.getLocation()
        );

        double entityDistance = start.distanceToSqr(
                entityHit.getLocation()
        );
        return entityDistance < blockDistance
                ? entityHit
                : blockHit;
    }
}