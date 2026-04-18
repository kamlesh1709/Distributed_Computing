import java.io.*;
import java.net.*;
import java.util.HashSet;
import java.util.Set;

public class GroupChatServer {

    // set to store client handlers
    private static final Set<ClientHandler> clientHandlers = new HashSet<>();

    public static void main(String[] args) { // main method to start the server
        System.out.println("Group Chat Server is running...");

        try(ServerSocket serverSocket = new ServerSocket(5000)){
            while(true){ // accept new clients
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: " + clientSocket.getInetAddress().getHostAddress());

                ClientHandler clientHandler = new ClientHandler(clientSocket);
                clientHandlers.add(clientHandler);
                
                Thread thread = new Thread(clientHandler);
                thread.start();
            }
        } catch (IOException e) {
            System.out.println("Error starting server: " + e.getMessage());
        }
    }

    // Broadcast message to all clients
    public static void broadcast(String message, ClientHandler excludeUser){
        for(ClientHandler client : clientHandlers){
            if(client != excludeUser){
                client.sendMessage(message);
            }
        }
    }

    // Remove Client
    public static void removeClient(ClientHandler clientHandler){
        clientHandlers.remove(clientHandler);
        System.out.println("Client disconnected: " +
                clientHandler.getClientSocket().getInetAddress().getHostAddress());
    }
}

// Client Handler class to handle client connections
class ClientHandler implements Runnable {
    private Socket clientSocket;
    private PrintWriter output;
    private BufferedReader input;
    private String clientName;

    public ClientHandler(Socket clientSocket){
        this.clientSocket = clientSocket;
    }

    @Override // override the run method to handle client connections
    public void run(){ // run method to handle client connections
        try {
            input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            output = new PrintWriter(clientSocket.getOutputStream(), true);

            output.println("Welcome to the group chat! Please enter your name: ");
            clientName = input.readLine();
            
            System.out.println(clientName + " has joined the chat");
            GroupChatServer.broadcast(clientName + " has joined the chat", this);

            String message;
            while((message = input.readLine()) != null){
                if(message.equalsIgnoreCase("exit")){
                    break;
                }
                GroupChatServer.broadcast(clientName + ": " + message, this);
            }
        } catch (IOException e) {
            System.out.println("Error handling client: " + e.getMessage());
        } finally {
            try {
                GroupChatServer.removeClient(this);
                clientSocket.close();
            } catch (IOException e) {
                System.out.println("Error closing client socket: " + e.getMessage());
            }
        }
    }

    public void sendMessage(String message){
        if (output != null) {
            output.println(message);
        }
    }

    public Socket getClientSocket() {
        return clientSocket;
    }
}
