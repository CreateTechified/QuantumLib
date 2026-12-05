package io.github.createtechified.quantumcore;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue LOG_ON_STARTUP = BUILDER // this ones just for debug
            .comment("Whether to log a message when QuantumLib finishes common setup")
            .define("logOnStartup", true);

    public static final ModConfigSpec SPEC = BUILDER.build();
}