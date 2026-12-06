package io.github.createtechified.quantumcore;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = QuantumLibReference.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class QuantumLibModClient {

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        QuantumLibReference.LOGGER.info("QuantumLib client setup complete");
    }
}
