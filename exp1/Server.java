import java.net.*;
import java.io.*;

class ClientHandler extends Thread {
    private Socket socket;
    private int clientId;

    public ClientHandler(Socket socket, int clientId) {
        this.socket = socket; //assign the socket to the client handler
        this.clientId = clientId; //assign the client id to the client handler
    }

    public void run(){
        try{
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            output.println("Client " + clientId + "connected to the server");

            String message;

            while((message = input.readLine()) != null){
                System.out.println("Received from Client" + clientId + ": " + message);

                if(message.equalsIgnoreCase("exit")){
                    output.println("Client " + clientId + " disconnected from the server");
                    break;
                }

                // Replyy 
                String response = "Message received from client "+ clientId + " was : " + message;

                output.println(response);
            }
        } catch (IOException e) {
            System.out.println("Error handling client" + clientId + ": " + e.getMessage());
        }
    }
}

public class Server {
    public static void main(String[] args) {

        int port = 5000;
        int clientCount = 0;

        try{
            ServerSocket serverSocket = new ServerSocket(port); //create a server socket on the port
            System.out.println("Server is running on port " + port + "....");

            while(true){
                Socket socket = serverSocket.accept();
                clientCount++;

                System.out.println("Client" + clientCount + "connected to the server");

                ClientHandler clientHandler = new ClientHandler(socket, clientCount);
                clientHandler.start();
            }
        } catch (IOException e) {
            System.out.println("Error starting server: " + e.getMessage());
        }
    }
}
        