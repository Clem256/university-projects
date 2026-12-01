/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import common.Message;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class Server {
        private List<ConnectedClient> clients;
    private int port;
    
    public Server(int port) throws IOException {
        this.clients = new ArrayList<ConnectedClient>();
        this.port = port;
        System.out.println("pre run");
        Thread threadConnection = new Thread((Runnable) new Connection(this));
        System.out.println("post thread");
        threadConnection.start();
        System.out.println("post start thread");
    }  

    public int getPort() {
        return port;
    }
    public void addClient(ConnectedClient newClient) throws IOException{
        this.clients.add(newClient);
        Message m = new Message(newClient.getId()+ "vient de se connecter", newClient.getId() + "");
        broadcastMessage(m , newClient.getId());
    }
    public void broadcastMessage(Message m , int id) throws IOException{
        for (ConnectedClient client : clients){
            if (client.getId() != id){
                client.SendMessage(m);
            }
        }
    }
    public void disconnectedClient(ConnectedClient discClient) throws IOException{
        discClient.closeClient();
    }
   
}
