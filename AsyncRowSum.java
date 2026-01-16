class RowSumThread extends Thread {
    private int[][] matrix;
    private int row;
    private int[] rowSums;

    public RowSumThread(int[][] matrix, int row, int[] rowSums) {
        this.matrix = matrix;
        this.row = row;
        this.rowSums = rowSums;
    }

    @Override
    public void run() {
        int sum = 0;
        for (int j = 0; j < matrix[row].length; j++) {
            sum += matrix[row][j];
        }
        rowSums[row] = sum;
    }
}

public class AsyncRowSum {
    public static void main(String[] args) {

        // 6×6 matrix initialization
        int[][] matrix = {
                {1, 2, 3, 4, 5, 6},
                {7, 8, 9, 10, 11, 12},
                {13, 14, 15, 16, 17, 18},
                {19, 20, 21, 22, 23, 24},
                {25, 26, 27, 28, 29, 30},
                {31, 32, 33, 34, 35, 36}
        };

        int rows = 6;
        int[] rowSums = new int[rows];
        RowSumThread[] threads = new RowSumThread[rows];

        // Create and start one thread per row
        for (int i = 0; i < rows; i++) {
            threads[i] = new RowSumThread(matrix, i, rowSums);
            threads[i].start();
        }

        // Wait for all threads to finish
        for (int i = 0; i < rows; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Display row sums after all threads complete
        System.out.println("Row sums:");
        for (int i = 0; i < rows; i++) {
            System.out.println("Row " + (i + 1) + " sum = " + rowSums[i]);
        }
    }
}
