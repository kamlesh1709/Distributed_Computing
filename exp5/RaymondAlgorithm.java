import java.util.*;

class Node {
    int id;
    int parent;
    boolean hasToken;
    Queue<Integer> requestQueue;

    Node(int id, int parent) {
        this.id = id;
        this.parent = parent;
        this.hasToken = false;
        this.requestQueue = new LinkedList<>();
    }
}

public class RaymondAlgorithm {

    static Node[] nodes;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = 5; // number of processes
        nodes = new Node[n];

        // Tree structure initialization
        nodes[0] = new Node(0, -1); // root
        nodes[1] = new Node(1, 0);
        nodes[2] = new Node(2, 1);
        nodes[3] = new Node(3, 1);
        nodes[4] = new Node(4, 2);

        // Root initially has the token
        nodes[0].hasToken = true;

        System.out.print("Enter the process who wants to enter the CS: ");
        int process = sc.nextInt();

        requestToken(process);

        sc.close();
    }

    static void requestToken(int pid) {

        Node node = nodes[pid];
        node.requestQueue.add(pid);

        if (!node.hasToken) {
            System.out.println("Process " + pid + " sending Request to parent Process " + node.parent);
            forwardRequest(pid, node.parent);
        } else {
            executeCS(pid);
        }
    }

    static void forwardRequest(int requester, int parent) {

        Node parentNode = nodes[parent];
        parentNode.requestQueue.add(requester);

        if (parentNode.hasToken) {

            System.out.println("Parent process " + parent + " has the token and sends the token to the request process " + requester);

            parentNode.hasToken = false;
            nodes[requester].hasToken = true;

            executeCS(requester);

        } else if (parentNode.parent != -1) {

            System.out.println("Process " + parent + " forwarding request to parent " + parentNode.parent);
            forwardRequest(requester, parentNode.parent);
        }
    }

    static void executeCS(int pid) {

        Node node = nodes[pid];

        System.out.println("\nRequest Queue: " + node.requestQueue);

        System.out.println("Process " + pid + " enters the Critical Section");

        node.requestQueue.poll();

        System.out.println("Request queue of process " + pid + " is empty.");

        System.out.println("Therefore, Release Critical Section");

        node.hasToken = false;

        // Return token to parent
        if (node.parent != -1) {
            nodes[node.parent].hasToken = true;
            System.out.println("Token returned to parent process " + node.parent);
        }
    }
}