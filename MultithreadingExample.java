/* Write a Java program that demonstrates the creation and use of threads */
// A class that extends Thread
class MyThread extends Thread {
    private String threadName;

    public MyThread(String name) {
        threadName = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " is printing: " + i);
            try {
                Thread.sleep(500); // Pause for 500 milliseconds
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
            }
        }
        System.out.println(threadName + " has finished.");
    }
}

public class MultithreadingExample {
    public static void main(String[] args) {
        System.out.println("Main thread starting...");

        // Creating threads
        MyThread thread1 = new MyThread("Thread 1");
        MyThread thread2 = new MyThread("Thread 2");

        // Starting threads
        thread1.start();
        thread2.start();

        // Main thread work
        for (int i = 1; i <= 3; i++) {
            System.out.println("Main thread is working...");
            try {
                Thread.sleep(700);
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted.");
            }
        }

        System.out.println("Main thread finished.");
    }
}
