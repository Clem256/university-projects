package server;

import common.Message;

import java.io.*;
import java.net.Socket;
import java.net.SocketException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConnectedClient implements Runnable {
    private static int idCounter = 1;
    private int id;
    private Server server;
    private Socket socket;
    private DataOutputStream out;
    private DataInputStream in;
    private boolean isActive = true;

    public ConnectedClient(Server server, Socket sockNewClient) throws IOException {
        this.server = server;
        this.socket = sockNewClient;
        id = idCounter++;
        out = new DataOutputStream(socket.getOutputStream());
        System.out.println("Nouvelle connexion id :" + id);
    }

    @Override
    public void run() {
        try {
            in = new DataInputStream(socket.getInputStream());
            byte[] receiveData = new byte[1000];
            while (isActive && in.read(receiveData, 0, 1000) != -1) {
                String m = new String(receiveData).trim();
                System.out.println("Message reçu : " + m);
                Message mess = new Message(String.valueOf(id), m);
                mess.setSender(String.valueOf(id));
                SendMessage(mess);
            }
        } catch (SocketException e) {
            System.out.println("Client disconnected: " + e.getMessage());
        } catch (IOException ex) {
            Logger.getLogger(ConnectedClient.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                closeClient();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void SendMessage(Message mess) throws IOException {
        try {
            out.writeBytes("HTTP/1.1 200 OK\r\n");
            String content = mess.getContent().trim();
            System.out.println("Message content: " + content); 

            if (content.contains("index.html")) {
                out.writeBytes("Content-Type: text/html\r\n");
                out.writeBytes("\r\n");
                InputStream inputStream = new FileInputStream("index.html");
                int byteRead;
                while ((byteRead = inputStream.read()) != -1) {
                    out.write(byteRead);
                }
                inputStream.close();
            } else if (content.contains(".mp4")) {
                out.writeBytes("Content-Type: video/mp4\r\n");
                out.writeBytes("\r\n");
                InputStream inputStream = new FileInputStream("test.mp4");
                int byteRead;
                while ((byteRead = inputStream.read()) != -1) {
                    out.write(byteRead);
                }
                inputStream.close();
            } else {
                out.writeBytes("Content-Type: image/png\r\n");
                out.writeBytes("\r\n");
                InputStream inputStream = new FileInputStream("img.png");
                int byteRead;
                while ((byteRead = inputStream.read()) != -1) {
                    out.write(byteRead);
                }
                inputStream.close();
            }
            out.flush();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error sending message: " + e.getMessage());
        } finally {
            closeClient();
        }
    }

    public void closeClient() throws IOException {
        in.close();
        out.close();
        socket.close();
    }

    public int getId() {
        return id;
    }
}