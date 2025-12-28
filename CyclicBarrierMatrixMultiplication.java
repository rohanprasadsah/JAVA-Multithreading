import java.util.concurrent.CyclicBarrier;

/*
 * This program demonstrates the use of CyclicBarrier
 * using a real-world example of matrix multiplication.
 *
 * Each thread computes one row of the result matrix.
 * All threads must finish their row computation before
 * the final result is printed.
 */
public class CyclicBarrierMatrixMultiplication {

    // Number of rows in the matrices
    static int ROWS = 3;

    // Number of columns in the matrices
    static int COLS = 3;

    /*
     * First input matrix (Matrix A)
     * Each row will be processed by a separate thread
     */
    static int[][] matrixA = {
            { 1, 2, 3 },
            { 4, 5, 6 },
            { 7, 8, 9 }
    };

    /*
     * Second input matrix (Matrix B)
     * Here it is an identity matrix for simplicity
     */
    static int[][] matrixB = {
            { 1, 0, 0 },
            { 0, 1, 0 },
            { 0, 0, 1 }
    };

    /*
     * Result matrix where multiplication output is stored
     * Each thread writes only to its own row, so no race condition
     */
    static int[][] result = new int[ROWS][COLS];

    public static void main(String[] args) {

        /*
         * CyclicBarrier is created with ROWS as the number of parties.
         * This means:
         * - Exactly ROWS threads must call await()
         * - Only then will the barrier be released
         *
         * Barrier action:
         * - Runs once
         * - Executed by the last thread that reaches the barrier
         * - Used here to print the final result matrix
         */
        CyclicBarrier barrier = new CyclicBarrier(ROWS, () -> {
            System.out.println("\nAll rows calculated. Final result matrix:");
            printMatrix(result);
        });

        /*
         * Create and start one thread per row.
         * Each thread is responsible for computing
         * one row of the result matrix.
         */
        for (int row = 0; row < ROWS; row++) {
            new Thread(new RowMultiplier(row, barrier)).start();
        }
    }

    /*
     * This Runnable represents a task that computes
     * a single row of the result matrix.
     */
    static class RowMultiplier implements Runnable {

        // The row index this thread is responsible for
        private int row;

        // Shared CyclicBarrier used to synchronize threads
        private CyclicBarrier barrier;

        // Constructor initializes row number and barrier reference
        RowMultiplier(int row, CyclicBarrier barrier) {
            this.row = row;
            this.barrier = barrier;
        }

        @Override
        public void run() {

            /*
             * Matrix multiplication logic:
             * For each column in the result matrix,
             * compute the dot product of:
             * - row of matrixA
             * - column of matrixB
             */
            for (int col = 0; col < COLS; col++) {
                for (int k = 0; k < COLS; k++) {
                    // Result[row][col]=A[row][0]×B[0][col]+A[row][1]×B[1][col]+A[row][2]×B[2][col]
                    result[row][col] += matrixA[row][k] * matrixB[k][col];
                }
            }

            // Indicate that this thread has finished computing its row
            System.out.println("Row " + row + " computed by " + Thread.currentThread().getName());

            try {
                /*
                 * barrier.await():
                 * - Makes the current thread wait
                 * - All threads must reach this point
                 * - Once all threads arrive, the barrier is released
                 * - Barrier action runs once
                 */
                barrier.await();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /*
     * Utility method to print a matrix
     * Called after all threads finish computation
     */
    static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}