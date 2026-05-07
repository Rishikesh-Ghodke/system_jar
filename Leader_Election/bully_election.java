import java.util.*;

public class Bully {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int coordinator = n - 1;

        System.out.println("\nInitial Coordinator is P" + coordinator);

        System.out.print("Enter process to crash: ");
        int crash = sc.nextInt();

        System.out.println("Process P" + crash + " crashed.");

        System.out.print("Enter process which starts election: ");
        int initiator = sc.nextInt();

        System.out.println("\nElection started by P" + initiator);

        int newCoordinator = initiator;

        int messages = 0;

        // START TIME
        long start = System.nanoTime();

        for (int i = initiator + 1; i < n; i++) {

            if (i != crash) {

                System.out.println("P" + initiator
                        + " sends ELECTION message to P" + i);

                messages++;

                System.out.println("P" + i
                        + " sends OK message to P" + initiator);

                messages++;

                newCoordinator = i;
            }
        }

        // END TIME
        long end = System.nanoTime();

        long totalTime = end - start;

        System.out.println("\nP" + newCoordinator
                + " becomes new Coordinator");

        System.out.println("\nTotal Messages Exchanged: " + messages);

        System.out.println("Execution Time: "
                + totalTime + " nanoseconds");

        System.out.println("Time Complexity: O(n^2)");
    }
}