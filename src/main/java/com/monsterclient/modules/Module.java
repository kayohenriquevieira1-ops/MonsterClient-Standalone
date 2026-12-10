
package com.monsterclient.modules;

import com.monsterclient.MonsterClient;
import com.monsterclient.events.EventListener;

public abstract class Module implements EventListener<Object> {

    public enum Category {
        COMBAT,
        MOVEMENT,
        RENDER,
        HUD,
        PLAYER,
        MISC
    }

    private final String name;
    private final String description;
    private final Category category;

    private int keyCode;
    private boolean enabled;

    public Module(
            String name,
            String description,
            Category category,
            int keyCode
    ) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.keyCode = keyCode;
        this.enabled = false;
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void setEnabled(boolean enabled) {
        if (this.enabled == enabled) {
            return;
        }

        this.enabled = enabled;

        if (enabled) {
            MonsterClient.getEventBus().register(Object.class, this);
            onEnable();
        } else {
            MonsterClient.getEventBus().unregister(Object.class, this);
            onDisable();
        }
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    public void onUpdate() {
    }

    @Override
    public void onEvent(Object event) {
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public int getKeyCode() {
        return keyCode;
    }

    public void setKeyCode(int keyCode) {
        this.keyCode = keyCode;
    }

    public boolean isEnabled() {
        return enabled;
    }
}
