package dev.dlrkor.superslime;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class SuperSlimeBlock extends Block {
    // A strong, consistent launch. Sneaking suppresses the bounce, like vanilla slime.
    private static final double LAUNCH_VELOCITY = 8.0;

    public SuperSlimeBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
        if (world.isClient || entity.isSneaking()) {
            return;
        }

        Vec3d velocity = entity.getVelocity();
        if (velocity.y < 0.0 || entity.isOnGround()) {
            entity.setVelocity(velocity.x, LAUNCH_VELOCITY, velocity.z);
            entity.velocityModified = true;
        }
    }
}
