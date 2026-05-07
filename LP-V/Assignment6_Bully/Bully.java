import java.util.*;

class Process {
    int id;
    boolean isAlive;

    Process(int id) {
        this.id = id;
        this.isAlive = true;
    }
}

public class Bully {
    static List<Process> processes = new ArrayList<>();

    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {
            processes.add(new Process(i));
        }

        // Simulate one process failure
        processes.get(4).isAlive = false; // highest ID fails

        int initiator = 2;
        System.out.println("Process " + initiator + " starts election");

        int leader = startElection(initiator);

        System.out.println("New Leader is Process " + leader);
    }

    static int startElection(int initiator) {
        int newLeader = initiator;

        for (Process p : processes) {
            if (p.id > initiator && p.isAlive) {
                System.out.println("Process " + initiator + " sends election message to " + p.id);
                newLeader = startElection(p.id);
            }
        }

        return newLeader;
    }
}
