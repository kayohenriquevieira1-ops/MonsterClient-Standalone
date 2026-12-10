
package com.monsterclient.events;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EventBus {

    private final Map<Class<?>, List<EventListener<?>>> listeners =
            new HashMap<Class<?>, List<EventListener<?>>>();

    public synchronized <T> void register(
            Class<T> eventType,
            EventListener<? super T> listener
    ) {
        if (eventType == null || listener == null) {
            return;
        }

        List<EventListener<?>> registered = listeners.get(eventType);

        if (registered == null) {
            registered = new ArrayList<EventListener<?>>();
            listeners.put(eventType, registered);
        }

        if (!registered.contains(listener)) {
            registered.add(listener);
        }
    }

    public synchronized <T> void unregister(
            Class<T> eventType,
            EventListener<? super T> listener
    ) {
        if (eventType == null || listener == null) {
            return;
        }

        List<EventListener<?>> registered = listeners.get(eventType);

        if (registered != null) {
            registered.remove(listener);

            if (registered.isEmpty()) {
                listeners.remove(eventType);
            }
        }
    }

    public void post(Object event) {
        if (event == null) {
            return;
        }

        List<EventListener<?>> registered =
                new ArrayList<EventListener<?>>();

        synchronized (this) {
            for (Map.Entry<Class<?>, List<EventListener<?>>> entry
                    : listeners.entrySet()) {

                if (entry.getKey().isAssignableFrom(event.getClass())) {
                    registered.addAll(entry.getValue());
                }
            }
        }

        for (EventListener<?> listener : registered) {
            dispatch(listener, event);
        }
    }

    @SuppressWarnings("unchecked")
    private void dispatch(EventListener<?> listener, Object event) {
        ((EventListener<Object>) listener).onEvent(event);
    }

    public synchronized int getListenerCount(Class<?> eventType) {
        List<EventListener<?>> registered = listeners.get(eventType);
        return registered == null ? 0 : registered.size();
    }

    public synchronized void clear() {
        listeners.clear();
    }
}
