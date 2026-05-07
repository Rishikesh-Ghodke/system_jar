import mpi.*;

public class MultiplicationMPI {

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

        int localProduct = 1;

        for (int i = 0; i < recv.length; i++) {

            localProduct *= recv[i];
        }

        System.out.println(
                "Process " + rank + " Local Product: " + localProduct
        );

        int[] globalProduct = new int[1];
        int[] localProductArr = {localProduct};

        MPI.COMM_WORLD.Reduce(
                localProductArr,
                0,
                globalProduct,
                0,
                1,
                MPI.INT,
                MPI.PROD,
                0
        );

        if (rank == 0) {

            System.out.println(
                    "Final Product: " + globalProduct[0]
            );
        }

        MPI.Finalize();
    }
}