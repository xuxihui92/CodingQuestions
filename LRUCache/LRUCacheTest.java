/**
 * Assertion tests for LRUCache.
 * Run via: ./run.sh
 */
public class LRUCacheTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        // LeetCode 146 example
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        assertEquals(1, cache.get(1), "get existing 1");
        cache.put(3, 3); // evicts 2
        assertEquals(-1, cache.get(2), "2 evicted");
        cache.put(4, 4); // evicts 1
        assertEquals(-1, cache.get(1), "1 evicted");
        assertEquals(3, cache.get(3), "get 3");
        assertEquals(4, cache.get(4), "get 4");

        // update existing key refreshes recency
        LRUCache c2 = new LRUCache(2);
        c2.put(1, 1);
        c2.put(2, 2);
        c2.put(1, 10); // update + move to head
        c2.put(3, 3);  // should evict 2, not 1
        assertEquals(10, c2.get(1), "updated value kept");
        assertEquals(-1, c2.get(2), "2 evicted after update of 1");
        assertEquals(3, c2.get(3), "3 present");

        // get refreshes recency
        LRUCache c3 = new LRUCache(2);
        c3.put(1, 1);
        c3.put(2, 2);
        c3.get(1);
        c3.put(3, 3); // evicts 2
        assertEquals(1, c3.get(1), "1 survived after get");
        assertEquals(-1, c3.get(2), "2 evicted after get(1)");

        // capacity 1
        LRUCache c4 = new LRUCache(1);
        c4.put(1, 1);
        assertEquals(1, c4.get(1), "cap1 get");
        c4.put(2, 2);
        assertEquals(-1, c4.get(1), "cap1 evict 1");
        assertEquals(2, c4.get(2), "cap1 keep 2");

        // missing key
        LRUCache c5 = new LRUCache(2);
        assertEquals(-1, c5.get(99), "missing key");

        // repeated put same key
        LRUCache c6 = new LRUCache(2);
        c6.put(1, 1);
        c6.put(1, 2);
        c6.put(1, 3);
        assertEquals(3, c6.get(1), "repeated put same key");
        c6.put(2, 2);
        c6.put(3, 3); // evicts oldest; only 1 was refreshed so 2 should go? 
        // order: put1, put1, put1, put2, put3 -> size 2 after put2; put3 evicts LRU
        // After puts of 1, only key 1 in cache. put2 -> [2,1] head=2. put3 evicts 1.
        assertEquals(-1, c6.get(1), "1 evicted when 3 inserted");
        assertEquals(2, c6.get(2), "2 still there");
        assertEquals(3, c6.get(3), "3 there");

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void assertEquals(int expected, int actual, String name) {
        if (expected == actual) {
            passed++;
            System.out.println("PASS  " + name + "  => " + actual);
        } else {
            failed++;
            System.out.println("FAIL  " + name + "  expected=" + expected + " actual=" + actual);
        }
    }
}
