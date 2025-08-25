package org.example.server;

public class Main {
    public static void main(String[] args) {
        KVServer server = new KVServer(6001);
        try {
            server.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
