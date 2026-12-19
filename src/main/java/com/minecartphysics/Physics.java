package com.minecartphysics;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import net.minecraft.text.Text;
import static net.minecraft.server.command.CommandManager.*;
public class Physics implements ModInitializer {
 public static double maxSpeed=-1, acceleration=-1, loss=-1;
 public static boolean momentum=true;
 public void onInitialize() {
  CommandRegistrationCallback.EVENT.register((dispatcher, access, env) -> {
   var root=literal("minecartphysics");
   
   root.executes(c -> { c.getSource().sendFeedback(() -> Text.literal("Max: "+maxSpeed+" b/s | Acceleration: "+acceleration+" | Loss: "+loss+" | Momentum: "+momentum), false); return 1; });
   root.then(literal("speed").requires(s -> s.getEntity() instanceof net.minecraft.server.network.ServerPlayerEntity player && s.getServer().isHost(player.getGameProfile())).then(argument("value", DoubleArgumentType.doubleArg(-1,100)).executes(c -> { maxSpeed=DoubleArgumentType.getDouble(c,"value"); return 1; })));
   root.then(literal("acceleration").requires(s -> s.getEntity() instanceof net.minecraft.server.network.ServerPlayerEntity player && s.getServer().isHost(player.getGameProfile())).then(argument("value", DoubleArgumentType.doubleArg(-1,10)).executes(c -> { acceleration=DoubleArgumentType.getDouble(c,"value"); return 1; })));
   root.then(literal("loss").requires(s -> s.getEntity() instanceof net.minecraft.server.network.ServerPlayerEntity player && s.getServer().isHost(player.getGameProfile())).then(argument("value", DoubleArgumentType.doubleArg(-1,10)).executes(c -> { loss=DoubleArgumentType.getDouble(c,"value"); return 1; })));
   root.then(literal("momentum").requires(s -> s.getEntity() instanceof net.minecraft.server.network.ServerPlayerEntity player && s.getServer().isHost(player.getGameProfile())).then(literal("on").executes(c -> { momentum=true;return 1;})).then(literal("off").executes(c -> { momentum=false;return 1;})));
   root.then(literal("check").executes(c -> { c.getSource().sendFeedback(() -> Text.literal("Max: "+maxSpeed+" b/s | Acceleration: "+acceleration+" | Loss: "+loss+" | Momentum: "+momentum+" (-1 = vanilla)"), false); return 1; }));
   dispatcher.register(root);
  });
 }
}
