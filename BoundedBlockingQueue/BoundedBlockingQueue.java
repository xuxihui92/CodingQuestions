import java.util.ArrayDeque;
import java.util.Queue;

/**
 * 【题目】有界阻塞队列（Bounded Blocking Queue）
 * 【要解决】多线程下的固定容量队列：满了 put 要阻塞，空了 take 要阻塞，保证线程安全。
 * 【思路关键词】synchronized + while + wait/notifyAll；注意用 while 防虚假唤醒。
 */
public class BoundedBlockingQueue {
    private final Queue<Integer> queue = new ArrayDeque<>();
    private final int capacity;

    public BoundedBlockingQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be > 0");
        }
        this.capacity = capacity;
    }

    public synchronized void put(int value) throws InterruptedException {
        while (queue.size() == capacity) {
            wait();
        }
        queue.offer(value);
        notifyAll();
    }

    public synchronized int take() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        int value = queue.poll();
        notifyAll();
        return value;
    }

    public synchronized int size() {
        return queue.size();
    }

    public static void main(String[] args) throws InterruptedException {
        BoundedBlockingQueue queue = new BoundedBlockingQueue(2);
        int items = 5;

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= items; i++) {
                    queue.put(i);
                    System.out.println("put " + i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= items; i++) {
                    int value = queue.take();
                    System.out.println("take " + value);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
        System.out.println("left " + queue.size());
    }
}