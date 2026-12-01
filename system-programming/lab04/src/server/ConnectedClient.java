/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import common.Message;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author User
 */
public class ConnectedClient implements Runnable{
    private static int idCounter = 1;
    private int id;
    private Server server;
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private boolean isActive = true;
    public ConnectedClient(Server server, Socket sockNewClient) throws IOException {
        this.server = server;
        this.socket = sockNewClient;
        id = idCounter;
        idCounter += 1;
        out = new ObjectOutputStream(socket.getOutputStream());
        System.out.println("Nouvelle connexion id :" + id);
        
    }

    @Override
    public void run() {
        try {
            in = new ObjectInputStream(socket.getInputStream());
            while(isActive){
                Message mess = (Message)in.readObject();
                if (mess != null){
                    mess.setSender(String.valueOf(id));
                }
                else {
                    throw new IOException("Client deconnecter");
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(ConnectedClient.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ConnectedClient.class.getName()).log(Level.SEVERE, null, ex);
            try {
                server.disconnectedClient(this);
            } catch (IOException ex1) {
                Logger.getLogger(ConnectedClient.class.getName()).log(Level.SEVERE, null, ex1);
            }
            isActive = false;
        }
    }
    public void SendMessage(Message mess) throws IOException{
        this.out.writeObject(mess);
        this.out.flush(); //pour s'assurer que les fluxs (tampons qui les gères) soit vide
    }
    public void closeClient() throws IOException{
        this.in.close();
        this.out.close();
        this.socket.close();
    }

    public int getId() {
        return id;
    }
    
}
