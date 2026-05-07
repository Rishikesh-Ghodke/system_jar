import mpi.*;

public class AdditionMPI {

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

        int localSum = 0;

        for (int i = 0; i < recv.length; i++) {

            localSum += recv[i];
        }

        System.out.println(
                "Process " + rank + " Local Sum: " + localSum
        );

        int[] globalSum = new int[1];
        int[] localSumArr = {localSum};

        MPI.COMM_WORLD.Reduce(
                localSumArr,
                0,
                globalSum,
                0,
                1,
                MPI.INT,
                MPI.SUM,
                0
        );

        if (rank == 0) {

            System.out.println(
                    "Final Sum: " + globalSum[0]
            );
        }

        MPI.Finalize();
    }
}


// 1.javac -cp "C:\mpj-v0_44\mpj-v0_44\lib\mpj.jar" MPISum.java     --- lib/mpj

// 2.$env:MPJ_HOME="C:\mpj-v0_44\mpj-v0_44"     -- main folder path
// 3.$env:Path="$env:MPJ_HOME\bin;$env:Path"

// 4.
// mpjrun.bat -np 4 SumMPI
// or
// & "C:\mpj-v0_44\mpj-v0_44\bin\mpjrun.bat" -np 4 SumMPI    --- /bin/mpjrun
