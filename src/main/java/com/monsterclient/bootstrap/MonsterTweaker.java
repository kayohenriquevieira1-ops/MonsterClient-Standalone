package com.monsterclient.bootstrap;

import com.monsterclient.MonsterClient;
import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.LaunchClassLoader;

import java.io.File;
import java.util.List;

public class MonsterTweaker implements ITweaker {

    @Override
    public void acceptOptions(
            List<String> args,
            File gameDir,
            File assetsDir,
            String profile
    ) {
    }

    @Override
    public void injectIntoClassLoader(LaunchClassLoader classLoader) {
        MonsterClient.initialize();
    }

    @Override
    public String getLaunchTarget() {
        return "net.minecraft.client.main.Main";
    }

    @Override
    public String[] getLaunchArguments() {
        return new String[0];
    }
}
