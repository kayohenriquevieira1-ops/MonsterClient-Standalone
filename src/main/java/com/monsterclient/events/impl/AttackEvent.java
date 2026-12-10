
package com.monsterclient.events.impl;

public final class AttackEvent {

    private final Object target;

    public AttackEvent(Object target) {
        this.target = target;
    }

    public Object getTarget() {
        return target;
    }
}
