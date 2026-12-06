package io.github.createtechified.quantumcore;

import com.mojang.logging.LogUtils;
import com.tterrag.registrate.Registrate;
import org.slf4j.Logger;

public final class QuantumLibReference {
    public static final String MODID = "quantumlib";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final Registrate REGISTRATE = Registrate.create(MODID);

    private QuantumLibReference() {}
}
