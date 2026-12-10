
package com.monsterclient.bootstrap;

import com.monsterclient.MonsterClient;
import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.LaunchClassLoader;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MonsterTweaker implements ITweaker {

    private static final String BUILD_DIAG = "BUILD-DIAG-20261210-A";
    private final List<String> launchArguments = new ArrayList<String>();

    @Override
    public void acceptOptions(List<String> args, File gameDir, File assetsDir, String profile) {
        launchArguments.clear();

        if (args != null) {
            launchArguments.addAll(args);
        }

        addOrRepairOption("--version", profile != null ? profile : "1.8.9");
        addOrRepairOption("--gameDir", gameDir != null ? gameDir.getAbsolutePath() : ".");
        addOrRepairOption("--assetsDir", assetsDir != null ? assetsDir.getAbsolutePath() : "assets");

        System.out.println("[Monster Client] " + BUILD_DIAG);
        System.out.println("[Monster Client] Argumentos recebidos: " + launchArguments);
        System.out.println("[Monster Client] Perfil: " + profile);
        System.out.println("[Monster Client] Pasta do jogo: " + gameDir);
    }

    private void addOrRepairOption(String option, String value) {
        int index = launchArguments.indexOf(option);

        if (index < 0) {
            launchArguments.add(option);
            launchArguments.add(value);
            return;
        }

        if (index + 1 >= launchArguments.size()
                || launchArguments.get(index + 1).startsWith("--")) {
            launchArguments.add(index + 1, value);
        }
    }

    @Override
    public void injectIntoClassLoader(LaunchClassLoader classLoader) {
        System.out.println("[Monster Client] " + BUILD_DIAG + " - Inicializando...");
        MonsterClient.initialize();
        classLoader.registerTransformer("com.monsterclient.bootstrap.MonsterClassTransformer");
        System.out.println("[Monster Client] Transformer registrado!");
    }

    @Override
    public String getLaunchTarget() {
        return "net.minecraft.client.main.Main";
    }

    @Override
    public String[] getLaunchArguments() {
        System.out.println("[Monster Client] Argumentos enviados ao Minecraft: " + launchArguments);
        return launchArguments.toArray(new String[0]);
    }
}
