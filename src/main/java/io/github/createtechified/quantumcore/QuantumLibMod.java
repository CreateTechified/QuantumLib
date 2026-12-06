package io.github.createtechified.quantumcore;

import io.github.createtechified.quantumcore.datagen.QuantumLibDatagen;
import io.github.createtechified.quantumcore.common.registry.QuantumLibBlockEntities;
import io.github.createtechified.quantumcore.common.registry.QuantumLibBlocks;
import io.github.createtechified.quantumcore.common.registry.QuantumLibItems;
import io.github.createtechified.quantumcore.common.registry.QuantumLibMenus;
import io.github.createtechified.quantumcore.common.registry.QuantumLibTab;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(QuantumLibReference.MODID)
public class QuantumLibMod {

    public QuantumLibMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        QuantumLibTab.TABS.register(modBus);
        QuantumLibMenus.DR.register(modBus);

        QuantumLibReference.REGISTRATE.defaultCreativeTab(QuantumLibTab.MAIN.getKey());
        QuantumLibItems.init();
        QuantumLibBlocks.init();
        QuantumLibBlockEntities.init();

        QuantumLibDatagen.registrateDatagen();

        modBus.addListener(this::commonSetup);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        if (Config.LOG_ON_STARTUP.get()) {
            QuantumLibReference.LOGGER.info("QuantumLib common setup complete");
        }
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(QuantumLibReference.MODID, path);
    }
}
