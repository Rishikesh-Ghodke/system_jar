import mpi.*;

public class ReciprocalMPI {

    public static void main(String args[]) throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int n = 8;
        int chunkSize = n / size;

        int[] send = null;
        int[] recv = new int[chunkSize];

        if (rank == 0) {

            send = new int[]{1,2,3,4,5,6,7,8};

        } else {

            send = new int[n];
        }

        MPI.COMM_WORLD.Scatter(
                send,
                0,
                chunkSize,
                MPI.INT,
                recv,
                0,
                chunkSize,
                MPI.INT,
                0
        );

        double[] reciprocalArr = new double[recv.length];

        for (int i = 0; i < recv.length; i++) {

            reciprocalArr[i] = 1.0 / recv[i];
        }

        System.out.print(
                "Process " + rank + " Reciprocal Values: "
        );

        for (int i = 0; i < reciprocalArr.length; i++) {

            System.out.print(reciprocalArr[i] + " ");
        }

        System.out.println();

        double[] finalReciprocal = new double[n];

        MPI.COMM_WORLD.Gather(
                reciprocalArr,
                0,
                chunkSize,
                MPI.DOUBLE,
                finalReciprocal,
                0,
                chunkSize,
                MPI.DOUBLE,
                0
        );

        if (rank == 0) {

            System.out.print("Final Reciprocal Array: ");

            for (int i = 0; i < finalReciprocal.length; i++) {

                System.out.print(finalReciprocal[i] + " ");
            }

            System.out.println();
        }

        MPI.Finalize();
    }
}