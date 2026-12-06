package io.github.createtechified.quantumcore.common.registry;

import com.tterrag.registrate.util.entry.ItemEntry;
import io.github.createtechified.quantumcore.QuantumLibReference;
import io.github.createtechified.quantumcore.common.TooltipItem;

public class QuantumLibItems {
    public static final ItemEntry<TooltipItem> QUBIT = QuantumLibReference.REGISTRATE
            .item("qubit", p -> new TooltipItem(p, "quantumlib.tooltip.wip"))
            .register();
    public static void init() {}
}
