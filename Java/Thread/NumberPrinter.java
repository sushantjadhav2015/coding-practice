package Thread;

// This class demonstrates printing odd and even numbers using two threads with 
// synchronized methods and wait/notify mechanism.
class NumberPrinter {

    private int number = 1;
    private final int MAX = 10;

    public synchronized void printOdd() {

        while (number <= MAX) {

            while (number <= MAX && number % 2 == 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            if (number <= MAX) {
                System.out.println("Odd Thread: " + number);
                number++;
                notifyAll();
            }
        }
    }

    public synchronized void printEven() {

        while (number <= MAX) {

            while (number <= MAX && number % 2 != 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            if (number <= MAX) {
                System.out.println("Even Thread: " + number);
                number++;
                notifyAll();
            }
        }
    }

    public static void main(String[] args) {

        NumberPrinter printer = new NumberPrinter();

        Thread oddThread = new Thread(() -> printer.printOdd());

        Thread evenThread = new Thread(() -> printer.printEven());

        oddThread.start();
        evenThread.start();
    }
}