package io.github.createtechified.quantumcore.datagen;

import com.tterrag.registrate.providers.ProviderType;
import io.github.createtechified.quantumcore.QuantumLibReference;
import io.github.createtechified.quantumcore.datagen.providers.LanguageHandler;

public class QuantumLibDatagen {

    public static void registrateDatagen() {
        QuantumLibReference.REGISTRATE.addDataGenerator(ProviderType.LANG, LanguageHandler::init);
    }
}
