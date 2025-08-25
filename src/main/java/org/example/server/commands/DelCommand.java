package org.example.server.commands;

import org.example.server.store.InMemoryStore;

import java.io.PrintWriter;

public class DelCommand implements Command {
    @Override
    public void execute(String[] args, InMemoryStore inMemoryStore, PrintWriter out) {
        if (args.length != 2){
            out.println("Usage: DEL <key>");
        }
        inMemoryStore.remove(args[1]);
        out.println("Deleted: " + args[1]);
    }
}
