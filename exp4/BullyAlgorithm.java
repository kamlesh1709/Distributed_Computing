import java.util.Scanner;

public class BullyAlgorithm {
    static int processes;
    static boolean[] active;
    static int coordinator;

    // Function to conduct elecction
    static void election(int initiator) {
        System.out.println("\nNew Election Started by Process "+ initiator);

        boolean higherProcessExists = false;

        for(int i=initiator+1; i<processes; i++){
            if(active[i]){
                higherProcessExists = true;
                System.out.println("Election message sent from "+ initiator + " to " + i);
                System.out.println("Okay message from "+ i);
                election(i); // Higher process continues election
                return;
            }
        }

        // If no higher active process found 
        coordinator = initiator;
        System.out.println("\nProcess "+ coordinator +" becomes the new Coordinator");

        // Inform all other processes
        for(int i=0; i<processes; i++){
            if(i != coordinator && active[i]){
                System.out.println("Message to process "+ i +": Coordinator is "+ coordinator);
            }
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Processes: ");
        processes = sc.nextInt();

        active = new boolean[processes];

        // Initially all processes are active 
        for(int i=0; i<processes; i++){
            active[i] = true;
        }

        // Highest Id process is coordinator initially 
        coordinator = processes - 1;
        System.out.println("Initial Coordinator is Process " + coordinator);

        // Simulate crash 
        System.out.print("Enter Process ID to crash: ");
        int crash = sc.nextInt();
        active[crash] = false;
        System.out.println("Process "+ crash + " hass crashed.");

        // Detect failure and start election 
        System.out.print("Enter Process ID to initiate election: ");
        int initiator = sc.nextInt();

        if (active[initiator]){
            election(initiator);
        } else {
            System.out.println("Initiator Process is not active.");
        }
        sc.close();
    }
}