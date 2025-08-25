package org.example.server.commands;

import org.example.server.store.InMemoryStore;

import java.io.PrintWriter;
import java.util.Optional;

public class GetCommand implements Command {
    @Override
    public void execute(String[] args, InMemoryStore inMemoryStore, PrintWriter out) {
        if (args.length != 2) {
            out.println("Usage: GET <key>");
        }
        Optional<String> value = inMemoryStore.get(args[1]);
        out.println(value.orElse("Key not found"));
    }
}
