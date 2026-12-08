package Thread;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

// This class demonstrates a producer-consumer scenario using a blocking queue.
public class BlockingQueueExample {
    public static void main(String[] args) {

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);

        // Producer
        Thread producer = new Thread(() -> {

            try {
                for (int i = 1; i <= 10; i++) {

                    queue.put(i);

                    System.out.println("Produced: " + i);
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer
        Thread consumer = new Thread(() -> {

            try {
                for (int i = 1; i <= 10; i++) {

                    int value = queue.take();

                    System.out.println("Consumed: " + value);
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}