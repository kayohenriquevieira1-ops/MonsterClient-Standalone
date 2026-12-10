package com.monsterclient;

public final class MonsterClient {

    public static final String NAME = "Monster Client";
    public static final String VERSION = "0.1.0";
    public static final String MINECRAFT_VERSION = "1.8.9";

    private static boolean initialized = false;

    private MonsterClient() {
    }

    public static void initialize() {
        if (initialized) {
            return;
        }

        initialized = true;

        log("================================");
        log("Monster Client iniciado!");
        log("Versao: " + VERSION);
        log("Minecraft: " + MINECRAFT_VERSION);
        log("Bootstrap carregado com sucesso!");
        log("================================");
    }

    public static void log(String message) {
        System.out.println("[Monster Client] " + message);
    }

    public static boolean isInitialized() {
        return initialized;
    }
}
