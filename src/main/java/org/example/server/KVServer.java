package org.example.server;

import org.example.server.commands.Command;
import org.example.server.commands.DelCommand;
import org.example.server.commands.GetCommand;
import org.example.server.commands.PutCommand;
import org.example.server.store.InMemoryStore;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

public class KVServer {
    private final Map<String, Command> commandRegistry = new HashMap<>();
    private final InMemoryStore inMemoryStore = new InMemoryStore();
    ServerSocket serverSocket;
    private final int port;

    public KVServer(int port) {
        commandRegistry.put("get",  new GetCommand());
        commandRegistry.put("put", new PutCommand());
        commandRegistry.put("del", new DelCommand());

        this.port = port;
    }

    public void handleClient(Socket clientSocket){
        try (BufferedReader reader =  new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             PrintWriter writer = new PrintWriter(clientSocket.getOutputStream(), true)
        ){
            String line;

            while ((line = reader.readLine()) != null){
                String[] splits = line.trim().split("\\s+");


                // Check for exit command
                if (splits[0].equalsIgnoreCase("exit")){
                    System.out.println("Closing connection to " +  clientSocket.getRemoteSocketAddress());
                    writer.println("Closing connection, bye!");
                    clientSocket.close();
                    return;
                }

                Command cmd = commandRegistry.get(splits[0].toLowerCase());
                if (cmd == null) {
                    writer.println("ERROR: Unknown command: " + splits[0]);
                }else{
                    cmd.execute(splits, inMemoryStore, writer);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void start() throws IOException {
        serverSocket = new ServerSocket(port);
        while(true){
            Socket clientSocket = serverSocket.accept();
            System.out.println("Accepted connection from " + clientSocket.getRemoteSocketAddress());
            new Thread(()->handleClient(clientSocket)).start();
        }
    }
}
