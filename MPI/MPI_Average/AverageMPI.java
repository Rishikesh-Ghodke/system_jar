import mpi.*;

public class AverageMPI {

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

        double localSum = 0;

        for (int i = 0; i < recv.length; i++) {

            localSum += recv[i];
        }

        double localAvg = localSum / recv.length;

        System.out.println(
                "Process " + rank + " Local Average: " + localAvg
        );

        double[] gatheredAvg = new double[size];

        MPI.COMM_WORLD.Gather(
                new double[]{localAvg},
                0,
                1,
                MPI.DOUBLE,
                gatheredAvg,
                0,
                1,
                MPI.DOUBLE,
                0
        );

        if (rank == 0) {

            double finalSum = 0;

            for (int i = 0; i < gatheredAvg.length; i++) {

                finalSum += gatheredAvg[i];
            }

            double finalAverage = finalSum / size;

            System.out.println(
                    "Final Average: " + finalAverage
            );
        }

        MPI.Finalize();
    }
}