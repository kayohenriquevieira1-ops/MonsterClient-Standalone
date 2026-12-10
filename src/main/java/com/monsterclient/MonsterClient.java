
package com.monsterclient;

import com.monsterclient.modules.ModuleManager;
import com.monsterclient.events.EventBus;

public final class MonsterClient {

    public static final String NAME = "Monster Client";
    public static final String VERSION = "0.1.0";
    public static final String MINECRAFT_VERSION = "1.8.9";

    private static final ModuleManager MODULE_MANAGER =
            new ModuleManager();

    private static final EventBus EVENT_BUS =
            new EventBus();

    private static boolean initialized = false;

    private MonsterClient() {
    }

    public static void initialize() {
        if (initialized) {
            return;
        }

        initialized = true;

        log("================================");
        log(NAME + " iniciado!");
        log("Versao: " + VERSION);
        log("Minecraft: " + MINECRAFT_VERSION);
        log("Gerenciador de modulos carregado!");
        log("Modulos registrados: "
                + MODULE_MANAGER.getModules().size());
        log("Sistema de eventos carregado!");
        log("Monster Client bootstrap concluido!");
        log("================================");
    }

    public static ModuleManager getModuleManager() {
        return MODULE_MANAGER;
    }

    public static EventBus getEventBus() {
        return EVENT_BUS;
    }

    public static void log(String message) {
        System.out.println("[Monster Client] " + message);
    }

    public static boolean isInitialized() {
        return initialized;
    }
}
