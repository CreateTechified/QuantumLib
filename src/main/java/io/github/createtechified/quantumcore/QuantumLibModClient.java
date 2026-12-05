package io.github.createtechified.quantumcore;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = QuantumLibReference.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = QuantumLibReference.MODID, value = Dist.CLIENT)
public class QuantumLibModClient {
    public QuantumLibModClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        QuantumLibReference.LOGGER.info("QuantumLib client setup complete");
    }
}