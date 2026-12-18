import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Assertion tests for BoundedBlockingQueue.
 * Run via: ./run.sh
 */
public class BoundedBlockingQueueTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) throws Exception {
        testIllegalCapacity();
        testPutTakeFifo();
        testSize();
        testProducerBlocksWhenFull();
        testConsumerBlocksWhenEmpty();
        testMultiProducerConsumer();
        testMainStyleDemo();

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void testIllegalCapacity() {
        try {
            new BoundedBlockingQueue(0);
            fail("capacity 0 should throw", "exception", "no exception");
        } catch (IllegalArgumentException e) {
            pass("capacity 0 throws");
        }
        try {
            new BoundedBlockingQueue(-1);
            fail("capacity -1 should throw", "exception", "no exception");
        } catch (IllegalArgumentException e) {
            pass("capacity -1 throws");
        }
    }

    private static void testPutTakeFifo() throws Exception {
        BoundedBlockingQueue q = new BoundedBlockingQueue(3);
        q.put(1);
        q.put(2);
        q.put(3);
        assertEquals(1, q.take(), "fifo first");
        assertEquals(2, q.take(), "fifo second");
        assertEquals(3, q.take(), "fifo third");
        assertEquals(0, q.size(), "empty after takes");
    }

    private static void testSize() throws Exception {
        BoundedBlockingQueue q = new BoundedBlockingQueue(2);
        assertEquals(0, q.size(), "initial size");
        q.put(10);
        assertEquals(1, q.size(), "size after one put");
        q.put(20);
        assertEquals(2, q.size(), "size at capacity");
        q.take();
        assertEquals(1, q.size(), "size after take");
    }

    private static void testProducerBlocksWhenFull() throws Exception {
        BoundedBlockingQueue q = new BoundedBlockingQueue(1);
        q.put(1);

        CountDownLatch started = new CountDownLatch(1);
        AtomicInteger putDone = new AtomicInteger(0);
        Thread producer = new Thread(() -> {
            try {
                started.countDown();
                q.put(2); // should block until consumer takes
                putDone.set(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        producer.start();
        assertTrue(started.await(1, TimeUnit.SECONDS), "producer started");
        Thread.sleep(100);
        assertEquals(0, putDone.get(), "producer still blocked while full");

        assertEquals(1, q.take(), "unblock by take");
        producer.join(1000);
        assertTrue(!producer.isAlive(), "producer finished after space");
        assertEquals(1, putDone.get(), "second put completed");
        assertEquals(2, q.take(), "took second value");
    }

    private static void testConsumerBlocksWhenEmpty() throws Exception {
        BoundedBlockingQueue q = new BoundedBlockingQueue(1);
        CountDownLatch started = new CountDownLatch(1);
        AtomicInteger taken = new AtomicInteger(-1);

        Thread consumer = new Thread(() -> {
            try {
                started.countDown();
                taken.set(q.take()); // should block until put
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        consumer.start();
        assertTrue(started.await(1, TimeUnit.SECONDS), "consumer started");
        Thread.sleep(100);
        assertEquals(-1, taken.get(), "consumer still blocked while empty");

        q.put(42);
        consumer.join(1000);
        assertTrue(!consumer.isAlive(), "consumer finished after put");
        assertEquals(42, taken.get(), "consumer received value");
    }

    private static void testMultiProducerConsumer() throws Exception {
        int capacity = 3;
        int perProducer = 50;
        int producers = 2;
        int consumers = 2;
        int total = perProducer * producers;

        BoundedBlockingQueue q = new BoundedBlockingQueue(capacity);
        List<Integer> collected = Collections.synchronizedList(new ArrayList<>());
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(producers + consumers);

        for (int p = 0; p < producers; p++) {
            final int base = p * perProducer;
            new Thread(() -> {
                try {
                    start.await();
                    for (int i = 1; i <= perProducer; i++) {
                        q.put(base + i);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    done.countDown();
                }
            }).start();
        }

        for (int c = 0; c < consumers; c++) {
            new Thread(() -> {
                try {
                    start.await();
                    for (int i = 0; i < total / consumers; i++) {
                        collected.add(q.take());
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    done.countDown();
                }
            }).start();
        }

        start.countDown();
        assertTrue(done.await(5, TimeUnit.SECONDS), "multi producer/consumer finished");
        assertEquals(total, collected.size(), "collected all items");
        assertEquals(0, q.size(), "queue empty at end");

        Collections.sort(collected);
        boolean ok = true;
        for (int i = 1; i <= total; i++) {
            if (collected.get(i - 1) != i) {
                ok = false;
                break;
            }
        }
        if (ok) {
            pass("multi: all values present exactly once");
        } else {
            fail("multi: all values present exactly once", "1..N", collected.toString());
        }
    }

    private static void testMainStyleDemo() throws Exception {
        BoundedBlockingQueue queue = new BoundedBlockingQueue(2);
        int items = 5;
        List<Integer> taken = Collections.synchronizedList(new ArrayList<>());

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= items; i++) {
                    queue.put(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= items; i++) {
                    taken.add(queue.take());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join(2000);
        consumer.join(2000);
        assertEquals(items, taken.size(), "demo took all items");
        assertEquals(0, queue.size(), "demo left empty");
    }

    private static void assertEquals(int expected, int actual, String name) {
        if (expected == actual) {
            pass(name + " => " + actual);
        } else {
            fail(name, String.valueOf(expected), String.valueOf(actual));
        }
    }

    private static void assertTrue(boolean actual, String name) {
        if (actual) {
            pass(name);
        } else {
            fail(name, "true", "false");
        }
    }

    private static void pass(String name) {
        passed++;
        System.out.println("PASS  " + name);
    }

    private static void fail(String name, String expected, String actual) {
        failed++;
        System.out.println("FAIL  " + name + "  expected=" + expected + " actual=" + actual);
    }
}
