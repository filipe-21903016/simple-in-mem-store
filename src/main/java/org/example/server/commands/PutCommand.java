package org.example.server.commands;

import org.example.server.store.InMemoryStore;

import java.io.PrintWriter;

public class PutCommand implements Command {
    @Override
    public void execute(String[] args, InMemoryStore inMemoryStore, PrintWriter out) {
        if (args.length != 3) {
            out.print("Usage: PUT <key> <value>");
        }

        inMemoryStore.put(args[1], args[2]);
        out.println("Stored: " + args[1] + " -> " + args[2]);
    }
}
