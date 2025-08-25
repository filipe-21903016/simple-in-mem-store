package org.example.server.store;

import java.util.Optional;

public interface KeyValueStore<T> {
    Optional<T> get(String key);
    void put(String key, T value);
    T remove(String key);
}
