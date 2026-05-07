import java.util.*;

class Process {
    int id;
    boolean hasToken = false;

    Process(int id) {
        this.id = id;
    }

    void execute() {
        System.out.println("Process " + id + " is executing critical section");
    }
}

public class TokenRing {
    public static void main(String[] args) {
        int n = 5; // number of processes
        List<Process> processes = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            processes.add(new Process(i));
        }

        // Initially first process has token
        processes.get(0).hasToken = true;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < n; j++) {
                Process p = processes.get(j);

                if (p.hasToken) {
                    p.execute();
                    p.hasToken = false;

                    // pass token to next process
                    processes.get((j + 1) % n).hasToken = true;

                    try {
                        Thread.sleep(500);
                    } catch (Exception e) {}
                }
            }
        }
    }
}
