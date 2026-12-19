package com.minecartphysics.mixin;
import com.minecartphysics.Physics;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Blocks;
import net.minecraft.block.PoweredRailBlock;
import net.minecraft.block.AbstractRailBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(AbstractMinecartEntity.class)
public abstract class CartMixin extends Entity {
 protected CartMixin(EntityType<?> type, World world) { super(type, world); }
 @Inject(method="getMaxSpeed", at=@At("HEAD"), cancellable=true)
 private void speed(CallbackInfoReturnable<Double> cir) { if (!getWorld().isClient && Physics.maxSpeed >= 0) cir.setReturnValue(Physics.maxSpeed/20.0); }
 @Inject(method="tick", at=@At("TAIL"))
 private void tickPhysics(CallbackInfo ci) {
  if(getWorld().isClient) return;
  BlockPos pos=getBlockPos();
  if (!(getWorld().getBlockState(pos).getBlock() instanceof AbstractRailBlock)) pos=pos.down();
  var state=getWorld().getBlockState(pos);
  if (!(state.getBlock() instanceof AbstractRailBlock)) return;
  Vec3d v=getVelocity(); double speed=Math.sqrt(v.x*v.x+v.z*v.z);
  if(speed<0.00001) return;
  boolean powered=state.isOf(Blocks.POWERED_RAIL)&&state.get(PoweredRailBlock.POWERED);
  boolean brake=state.isOf(Blocks.POWERED_RAIL)&&!state.get(PoweredRailBlock.POWERED);
  double target=speed;
  if(powered && Physics.acceleration >= 0) target+=Physics.acceleration/400.0;
  else if(!powered && !brake && Physics.loss >= 0) target=Math.max(0,speed-Physics.loss/400.0);
  if(!Physics.momentum && !powered && !brake) target=Math.max(0,target*0.95);
  if(Physics.maxSpeed >= 0) target=Math.min(target,Physics.maxSpeed/20.0);
  setVelocity(v.x*target/speed,v.y,v.z*target/speed);
 }
}
