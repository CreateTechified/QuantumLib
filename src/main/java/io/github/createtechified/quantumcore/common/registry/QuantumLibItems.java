package io.github.createtechified.quantumcore.common.registry;

import com.tterrag.registrate.util.entry.ItemEntry;
import io.github.createtechified.quantumcore.QuantumLibReference;
import io.github.createtechified.quantumcore.common.TooltipItem;
import net.minecraft.world.item.Item;

public class QuantumLibItems {
    public static final ItemEntry<TooltipItem> QUBIT = QuantumLibReference.REGISTRATE
            .item("qubit", p -> new TooltipItem(p, "quantumlib.tooltip.wip"))
            .register();
    public static void init() {}
}