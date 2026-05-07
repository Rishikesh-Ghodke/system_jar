import java.util.*;

public class RingElection {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        // Initial coordinator = highest process
        int coordinator = n - 1;

        System.out.println("\nInitial Coordinator is P" + coordinator);

        // Crash process
        System.out.print("Enter process to crash: ");
        int crash = sc.nextInt();

        System.out.println("Process P" + crash + " crashed.");

        // Election initiator
        System.out.print("Enter process which starts election: ");
        int initiator = sc.nextInt();

        System.out.println("\nElection Message Passing:");

        int max = -1;

        int i = initiator;

        int messages = 0;

        // Start Time
        long start = System.nanoTime();

        do {

            // Skip crashed process
            if (i != crash) {

                System.out.println("Process P" + i
                        + " passes election message");

                messages++;

                // Find highest active process
                if (i > max) {
                    max = i;
                }
            }

            // Circular ring movement
            i = (i + 1) % n;

        } while (i != initiator);

        // End Time
        long end = System.nanoTime();

        long totalTime = end - start;

        coordinator = max;

        System.out.println("\nProcess P" + coordinator
                + " becomes new Coordinator");

        System.out.println("\nTotal Messages Exchanged: "
                + messages);

        System.out.println("Execution Time: "
                + totalTime + " nanoseconds");

        System.out.println("Time Complexity: O(n)");
    }
}