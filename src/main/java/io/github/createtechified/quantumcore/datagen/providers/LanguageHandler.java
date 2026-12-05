package io.github.createtechified.quantumcore.datagen.providers;

import com.tterrag.registrate.providers.RegistrateLangProvider;
import io.github.createtechified.quantumcore.QuantumLibReference;

public class LanguageHandler {

    public static void init(RegistrateLangProvider provider) {
        provider.add("itemGroup." + QuantumLibReference.MODID + ".main", "Quantum Library");
        provider.add("quantumlib.tooltip.wip", "§c[!] This feature is currently Work In Progress!§r\n§7Things might not work as expected or might be changed/completely removed.");
    }
}