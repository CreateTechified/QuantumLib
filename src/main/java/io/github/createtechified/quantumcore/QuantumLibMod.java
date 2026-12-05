package io.github.createtechified.quantumcore;

import io.github.createtechified.quantumcore.datagen.QuantumLibDatagen;
import io.github.createtechified.quantumcore.common.registry.QuantumLibBlockEntities;
import io.github.createtechified.quantumcore.common.registry.QuantumLibBlocks;
import io.github.createtechified.quantumcore.common.registry.QuantumLibItems;
import io.github.createtechified.quantumcore.common.registry.QuantumLibMenus;
import io.github.createtechified.quantumcore.common.registry.QuantumLibTab;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(QuantumLibReference.MODID)
public class QuantumLibMod {

    public QuantumLibMod(IEventBus modBus, ModContainer container) {
        QuantumLibTab.TABS.register(modBus);
        QuantumLibMenus.DR.register(modBus);

        QuantumLibReference.REGISTRATE.defaultCreativeTab(QuantumLibTab.MAIN.getKey());
        QuantumLibItems.init();
        QuantumLibBlocks.init();
        QuantumLibBlockEntities.init();

        QuantumLibDatagen.registrateDatagen();

        modBus.addListener(this::commonSetup);
        container.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        if (Config.LOG_ON_STARTUP.get()) {
            QuantumLibReference.LOGGER.info("QuantumLib common setup complete");
        }
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(QuantumLibReference.MODID, path);
    }
}