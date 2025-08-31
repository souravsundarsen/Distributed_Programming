/*   critical section Code:  
-------------------------------------- */
import java.util.concurrent.Semaphore;

public class CriticalSectionDemo {

    // Semaphore to ensure mutual exclusion
    private static final Semaphore semaphore = new Semaphore(1);

    // Shared resource (critical section)
    private static int sharedCounter = 0;

    public static void main(String[] args) {
        // Create two threads simulating concurrent access
        Thread thread1 = new Thread(new Worker("Thread-1"));
        Thread thread2 = new Thread(new Worker("Thread-2"));

        // Start the threads
        thread1.start();
        thread2.start();
    }

    static class Worker implements Runnable {
        private final String threadName;

        Worker(String name) {
            this.threadName = name;
        }

        @Override
        public void run() {
            try {
                System.out.println(threadName + " is waiting to enter the critical section.");
                
                // Acquire the semaphore before entering the critical section
                semaphore.acquire();
                
                System.out.println(threadName + " has entered the critical section.");

                // Simulate critical section work
                for (int i = 0; i < 5; i++) {
                    sharedCounter++;
                    System.out.println(threadName + " is processing. Counter: " + sharedCounter);
                    Thread.sleep(500); // Simulate work by sleeping
                }

                System.out.println(threadName + " is leaving the critical section.");

            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                // Release the semaphore to allow other threads to enter
                semaphore.release();
            }
        }
    }
}
