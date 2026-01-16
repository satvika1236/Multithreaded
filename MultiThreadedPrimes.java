class PrimeThread extends Thread {
    private int start;
    private int end;

    public PrimeThread(int start, int end) {
        this.start = start;
        this.end = end;
    }


    private boolean isPrime(int number) {
        if (number <= 1)
            return false;

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0)
                return false;
        }
        return true;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.println("Thread " + Thread.currentThread().getName()
                        + " -> " + i);
            }
        }
    }
}

public class MultiThreadedPrimes {
    public static void main(String[] args) {

        int totalThreads = 10;
        int range = 1000 / totalThreads;

        PrimeThread[] threads = new PrimeThread[totalThreads];

        int start = 1;

        for (int i = 0; i < totalThreads; i++) {
            int end = start + range - 1;

            threads[i] = new PrimeThread(start, end);
            threads[i].start();

            start = end + 1;
        }


        for (int i = 0; i < totalThreads; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("All threads have finished execution.");
    }
}
