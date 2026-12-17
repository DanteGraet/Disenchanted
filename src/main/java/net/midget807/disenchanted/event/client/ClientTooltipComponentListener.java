package net.midget807.disenchanted.event.client;

import net.fabricmc.fabric.api.client.rendering.v1.ClientTooltipComponentCallback;
import net.midget807.disenchanted.component.TripleShotTooltip;
import net.midget807.disenchanted.item.client.ClientTripleShotTooltip;

public class ClientTooltipComponentListener {
    public static void execute() {
        ClientTooltipComponentCallback.EVENT.register(component -> {
            if (component instanceof TripleShotTooltip tooltip) {
                return new ClientTripleShotTooltip(tooltip.contents());
            }
            return null;
        });
    }
}
