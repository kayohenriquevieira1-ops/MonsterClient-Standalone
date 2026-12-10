
package com.monsterclient.bootstrap;

import com.monsterclient.MonsterClient;
import net.minecraft.launchwrapper.IClassTransformer;

public final class MonsterClassTransformer
        implements IClassTransformer {

    private boolean minecraftDetected = false;

    @Override
    public byte[] transform(
            String name,
            String transformedName,
            byte[] basicClass
    ) {
        if (!minecraftDetected
                && "net.minecraft.client.Minecraft".equals(
                        transformedName)) {

            minecraftDetected = true;

            MonsterClient.log(
                    "Minecraft 1.8.9 detectado pelo Transformer!"
            );
        }

        return basicClass;
    }
}
