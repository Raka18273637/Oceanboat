package com.oceanboat;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod(modid = "oceanboat", name = "OceanBoat", version = "1.0")
public class OceanBoat {

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.player == null || mc.world == null) return;

        EntityPlayer player = mc.player;
        if (player.getRidingEntity() instanceof EntityBoat) {
            EntityBoat boat = (EntityBoat) player.getRidingEntity();
            long time = mc.world.getWorldTime();
            double wave = Math.sin(time * 0.25) * 0.08;
            double wave2 = Math.cos(time * 0.18) * 0.06;
            boat.motionY += wave * 0.05;
            boat.rotationPitch = (float) (wave2 * 8.0);
            boat.rotationYaw += Math.sin(time * 0.1) * 0.15;
        }
    }
  }
