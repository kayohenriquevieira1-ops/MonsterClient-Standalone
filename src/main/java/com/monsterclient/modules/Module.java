
package com.monsterclient.modules;

public abstract class Module {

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
            onEnable();
        } else {
            onDisable();
        }
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    public void onUpdate() {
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
