
package com.monsterclient.events.impl;

public final class UpdateEvent {

    public enum Phase {
        PRE,
        POST
    }

    private final Phase phase;

    public UpdateEvent(Phase phase) {
        this.phase = phase == null ? Phase.PRE : phase;
    }

    public Phase getPhase() {
        return phase;
    }

    public boolean isPre() {
        return phase == Phase.PRE;
    }

    public boolean isPost() {
        return phase == Phase.POST;
    }
}
