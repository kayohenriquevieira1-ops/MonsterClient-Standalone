
package com.monsterclient.bootstrap;

import com.monsterclient.MonsterClient;
import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.LaunchClassLoader;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MonsterTweaker implements ITweaker {

    private List<String> launchArguments =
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
    }

    @Override
    public void injectIntoClassLoader(
            LaunchClassLoader classLoader
    ) {
        MonsterClient.initialize();

        classLoader.registerTransformer(
                "com.monsterclient.bootstrap.MonsterClassTransformer"
        );
    }

    @Override
    public String getLaunchTarget() {
        return "net.minecraft.client.main.Main";
    }

    @Override
    public String[] getLaunchArguments() {
        return launchArguments.toArray(new String[0]);
    }
}
