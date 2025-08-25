package org.example.server.store;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryStore implements KeyValueStore<String> {
    private final ConcurrentHashMap<String,String> kv = new ConcurrentHashMap<>();

    @Override
    public Optional<String> get(String key) {
        return Optional.ofNullable(kv.get(key));
    }

    @Override
    public void put(String key, String value) {
        kv.put(key,value);
    }

    @Override
    public String remove(String key) {
        return kv.remove(key);
    }
}
