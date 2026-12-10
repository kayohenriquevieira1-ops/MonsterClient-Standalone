
package com.monsterclient.events;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EventBus {

    public interface Listener<T> {
        void onEvent(T event);
    }

    private final Map<Class<?>, List<Listener<?>>> listeners =
            new HashMap<Class<?>, List<Listener<?>>>();

    public synchronized <T> void register(
            Class<T> eventType,
            Listener<T> listener
    ) {
        if (eventType == null || listener == null) {
            return;
        }

        List<Listener<?>> registered = listeners.get(eventType);

        if (registered == null) {
            registered = new ArrayList<Listener<?>>();
            listeners.put(eventType, registered);
        }

        if (!registered.contains(listener)) {
            registered.add(listener);
        }
    }

    public synchronized <T> void unregister(
            Class<T> eventType,
            Listener<T> listener
    ) {
        if (eventType == null || listener == null) {
            return;
        }

        List<Listener<?>> registered = listeners.get(eventType);

        if (registered != null) {
            registered.remove(listener);

            if (registered.isEmpty()) {
                listeners.remove(eventType);
            }
        }
    }

    public <T> void post(T event) {
        if (event == null) {
            return;
        }

        List<Listener<?>> registered;

        synchronized (this) {
            List<Listener<?>> current = listeners.get(event.getClass());

            if (current == null || current.isEmpty()) {
                return;
            }

            registered = new ArrayList<Listener<?>>(current);
        }

        for (Listener<?> listener : registered) {
            dispatch(listener, event);
        }
    }

    @SuppressWarnings("unchecked")
    private <T> void dispatch(Listener<?> listener, T event) {
        ((Listener<T>) listener).onEvent(event);
    }

    public synchronized int getListenerCount(Class<?> eventType) {
        List<Listener<?>> registered = listeners.get(eventType);
        return registered == null ? 0 : registered.size();
    }

    public synchronized void clear() {
        listeners.clear();
    }
}
