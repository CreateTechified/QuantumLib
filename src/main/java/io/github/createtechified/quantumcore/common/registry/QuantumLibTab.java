package io.github.createtechified.quantumcore.common.registry;

import io.github.createtechified.quantumcore.QuantumLibReference;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class QuantumLibTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, QuantumLibReference.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + QuantumLibReference.MODID + ".main"))
                    .icon(() -> new ItemStack(QuantumLibItems.QUBIT.get()))
                    .build());
}
