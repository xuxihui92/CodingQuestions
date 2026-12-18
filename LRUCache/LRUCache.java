import java.util.HashMap;
import java.util.Map;

/**
 * 【题目】LRU 缓存（LRU Cache，LeetCode 146）
 * 【要解决】实现固定容量缓存：get/put 都是 O(1)；超出容量时淘汰最久未使用的 key。
 * 【思路关键词】HashMap 找节点 + 双向链表维护使用顺序；假头/假尾；get/put 都移到头部。
 */
public class LRUCache {
    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(0, 0); // 假头，后面是最近使用的节点
    private final Node tail = new Node(0, 0); // 假尾，前面是最久没用的节点

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }
        remove(node);
        addToHead(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {
            node.value = value;
            remove(node);
            addToHead(node);
            return;
        }
        node = new Node(key, value);
        map.put(key, node);
        addToHead(node);
        if (map.size() > capacity) {
            Node tail = removeTail();
            map.remove(tail.key);
        }
    }

    // 把 node 从链表中间拆下来
    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // 把 node 接到 head 后面，也就是最近使用的一头
    private void addToHead(Node node) {
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
        node.prev = head;
    }

    // 删掉最久没用的节点，并返回它，方便从 HashMap 里删掉它的 key
    private Node removeTail() {
        Node node = tail.prev;
        remove(node);
        return node;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1)); // 期望 1
        cache.put(3, 3);                  // 删掉 key 2
        System.out.println(cache.get(2)); // 期望 -1
        cache.put(4, 4);                  // 删掉 key 1
        System.out.println(cache.get(1)); // 期望 -1
        System.out.println(cache.get(3)); // 期望 3
        System.out.println(cache.get(4)); // 期望 4
    }
}