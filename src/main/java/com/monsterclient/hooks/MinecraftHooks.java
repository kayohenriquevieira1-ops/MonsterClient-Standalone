
package com.monsterclient.hooks;

import com.monsterclient.MonsterClient;
import com.monsterclient.events.impl.UpdateEvent;

public final class MinecraftHooks {

    private MinecraftHooks() {
    }

    public static void onUpdate() {
        if (!MonsterClient.isInitialized()) {
            return;
        }

        MonsterClient.getEventBus().post(
                new UpdateEvent(UpdateEvent.Phase.PRE)
        );

        MonsterClient.getModuleManager().onUpdate();

        MonsterClient.getEventBus().post(
                new UpdateEvent(UpdateEvent.Phase.POST)
        );
    }
}
