
package com.monsterclient.events.impl;

public final class MouseEvent {

    private final int button;
    private final boolean pressed;

    public MouseEvent(int button, boolean pressed) {
        this.button = button;
        this.pressed = pressed;
    }

    public int getButton() {
        return button;
    }

    public boolean isPressed() {
        return pressed;
    }
}
