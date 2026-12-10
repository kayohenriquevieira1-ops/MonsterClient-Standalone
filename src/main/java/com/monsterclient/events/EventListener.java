
package com.monsterclient.events;

public interface EventListener<T> {

    void onEvent(T event);
}
