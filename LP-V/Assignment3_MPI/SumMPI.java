import mpi.*;

public class SumMPI {
    public static void main(String args[]) throws Exception {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int N = 8;
        int[] data = new int[N];

        if(rank == 0){
            for(int i=0;i<N;i++){
                data[i] = i+1; // 1 to 8
            }
        }

        int chunk = N/size;
        int[] recv = new int[chunk];

        MPI.COMM_WORLD.Scatter(data,0,chunk,MPI.INT,recv,0,chunk,MPI.INT,0);

        int localSum = 0;
        for(int i=0;i<chunk;i++){
            localSum += recv[i];
        }

        System.out.println("Process " + rank + " local sum = " + localSum);

        int[] total = new int[1];

        MPI.COMM_WORLD.Reduce(new int[]{localSum},0,total,0,1,MPI.INT,MPI.SUM,0);

        if(rank == 0){
            System.out.println("Total Sum = " + total[0]);
        }

        MPI.Finalize();
    }
}
