package io.github.createtechified.quantumcore;

import net.minecraftforge.common.ForgeConfigSpec;

public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue LOG_ON_STARTUP = BUILDER // this ones just for debug
            .comment("Whether to log a message when QuantumLib finishes common setup")
            .define("logOnStartup", true);

    public static final ForgeConfigSpec SPEC = BUILDER.build();
}
