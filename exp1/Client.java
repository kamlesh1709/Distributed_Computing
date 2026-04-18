import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        String serverAddress = "localhost";
        int port = 5000;

        try{
            Socket socket = new Socket(serverAddress, port);
            
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in);

            System.out.println("Connected to the server....");
            System.out.println(input.readLine());

            while (true){
                System.out.print("Enter a message for server: ");
                String message = scanner.nextLine();
                output.println(message);

                String response = input.readLine();
                System.out.println(response);

                if(message.equalsIgnoreCase("exit")){
                    output.println("Client disconnected from the server");
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error connecting to the server: " + e.getMessage());
        }
    }
}