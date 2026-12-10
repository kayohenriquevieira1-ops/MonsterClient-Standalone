
package com.monsterclient.bootstrap;

import com.monsterclient.MonsterClient;
import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.LaunchClassLoader;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MonsterTweaker implements ITweaker {

    private final List<String> launchArguments =
            new ArrayList<String>();

    @Override
    public void acceptOptions(
            List<String> args,
            File gameDir,
            File assetsDir,
            String profile
    ) {
        launchArguments.clear();

        if (args != null) {
            launchArguments.addAll(args);
        }

        addOptionIfMissing(
                "--version",
                profile != null ? profile : "1.8.9"
        );

        addOptionIfMissing(
                "--gameDir",
                gameDir != null ? gameDir.getAbsolutePath() : "."
        );

        addOptionIfMissing(
                "--assetsDir",
                assetsDir != null ? assetsDir.getAbsolutePath() : "assets"
        );

        System.out.println(
                "[Monster Client] Argumentos recebidos: " + launchArguments
        );

        System.out.println(
                "[Monster Client] Perfil: " + profile
        );

        System.out.println(
                "[Monster Client] Pasta do jogo: " + gameDir
        );
    }

    private void addOptionIfMissing(String option, String value) {
        if (!launchArguments.contains(option)) {
            launchArguments.add(option);
            launchArguments.add(value);
        }
    }

    @Override
    public void injectIntoClassLoader(
            LaunchClassLoader classLoader
    ) {
        System.out.println("[Monster Client] Inicializando...");

        MonsterClient.initialize();

        classLoader.registerTransformer(
                "com.monsterclient.bootstrap.MonsterClassTransformer"
        );

        System.out.println(
                "[Monster Client] Transformer registrado!"
        );
    }

    @Override
    public String getLaunchTarget() {
        return "net.minecraft.client.main.Main";
    }

    @Override
    public String[] getLaunchArguments() {
        System.out.println(
                "[Monster Client] Argumentos enviados ao Minecraft: "
                        + launchArguments
        );

        return launchArguments.toArray(new String[0]);
    }
}
