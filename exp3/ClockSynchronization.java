import java.util.*;

class Process {
    int clock;
    String name;

    Process(String name, int clock){
        this.name = name;
        this.clock = clock;
    }

    // Send packet 
    public int sendPacket() {
        clock++;
        System.out.print("\n");
        System.out.println(name + " sent a packet at time " + clock);
        return clock;
    }

    // Receive Packet
    public void receivePacket(int senderClock) {
        clock = Math.max(clock,senderClock) + 1;
        System.out.print("\n");
        System.out.println(name + " received a packet at time " + clock);
    }
}

public class ClockSynchronization {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // Set initial clock values 
        System.out.print("\nEnter Initial Time for Process 1:");
        int t1 = sc.nextInt();
        System.out.print("\nEnter Initial Time for Process 2:");
        int t2 = sc.nextInt();

        sc.nextLine();

        // Initial Clock values
        Process p1 = new Process("Process 1",t1);
        Process p2 = new Process("Process 2",t2);

        System.out.println("\nProcess 1 initial time: " + p1.clock);
        System.out.println("Process 2 initial time: " + p2.clock);

        while(true) {
            System.out.println("\nProcess 1: Enter 'send' to send packet or 'exit' to quit:");
            String input1 = sc.nextLine();

            if(input1.equalsIgnoreCase("exit")){
                break;
            }

            System.out.println("\nProcess 2: Enter 'send' to send packet or 'exit' to quit:");
            String input2 = sc.nextLine();

            if(input2.equalsIgnoreCase("exit")){
                break;
            }

            int p1Clock = -1;
            int p2Clock = -1;

            // Process 1 Sending 
            if(input1.equalsIgnoreCase("send")){
                p1Clock = p1.sendPacket();
            }

            // Process 2 sending
            if (input2.equalsIgnoreCase("send")) {
                p2Clock = p2.sendPacket();
            }

            // Packet receiving
            if (p1Clock != -1) {
                p2.receivePacket(p1Clock);
            }

            if (p2Clock != -1) {
                p1.receivePacket(p2Clock);
            }
         }
        sc.close();
    }
}