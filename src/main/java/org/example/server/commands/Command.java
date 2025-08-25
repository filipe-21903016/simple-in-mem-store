package org.example.server.commands;

import org.example.server.store.InMemoryStore;

import java.io.PrintWriter;

public interface Command {
    void execute(String[] args, InMemoryStore inMemoryStore, PrintWriter out);
}
