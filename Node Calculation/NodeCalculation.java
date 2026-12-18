/**
 * 【题目】链表节点计数（Node Calculation / 分布式风格双向链表计数）
 * 【要解决】在双向链表上任选一个发起者，只通过左右发消息，算出整条链有多少个节点。
 * 【思路关键词】向左右发 REQUEST；端点回 RESPONSE(1)；中间节点 count+1 回传；
 *             total = leftCount + rightCount + 1；多次查询前要清掉旧 initiator。
 */

enum Kind { REQUEST, RESPONSE }

class Message {
    final Kind kind;
    final int count;

    Message(Kind kind, int count) {
        this.kind = kind;
        this.count = count;
    }

    /** 发起一次“请帮我往那一侧数一数”的请求，count 无意义，用 0 占位。 */
    static Message request() {
        return new Message(Kind.REQUEST, 0);
    }

    /** 带回某一侧已经数到的节点个数。 */
    static Message response(int count) {
        return new Message(Kind.RESPONSE, count);
    }
}

class Node {
    Node left;
    Node right;

    boolean initiator;   // 是否是本次查询的发起者
    boolean leftDone;    // 左侧结果是否已收回
    boolean rightDone;   // 右侧结果是否已收回
    int leftCount;       // 发起者左边有多少个节点
    int rightCount;      // 发起者右边有多少个节点
    Integer total;       // 整条链的总节点数；未算完时为 null

    /** 是否是整条链的最左端（没有左邻居）。 */
    boolean isLeftMost() {
        return left == null;
    }

    /** 是否是整条链的最右端（没有右邻居）。 */
    boolean isRightMost() {
        return right == null;
    }

    /** 把消息发给左邻居；左邻居会通过 receiveMessageFromRight 收到。 */
    void sendMessageToLeft(Message m) {
        if (left != null) {
            left.receiveMessageFromRight(m);
        }
    }

    /** 把消息发给右邻居；右邻居会通过 receiveMessageFromLeft 收到。 */
    void sendMessageToRight(Message m) {
        if (right != null) {
            right.receiveMessageFromLeft(m);
        }
    }

    /**
     * 由当前节点发起一次全链计数：
     * 1) 向左、向右各发 REQUEST（若自己已是端点则该侧直接记为完成）
     * 2) 两侧都收回 RESPONSE 后，在 finishIfReady 里算出 total
     */
    void startQuery() {
        // 同一条链上可能发起过多次查询，先清掉所有节点的 initiator，避免旧发起者截获 RESPONSE
        Node cursor = this;
        while (cursor.left != null) {
            cursor = cursor.left;
        }
        while (cursor != null) {
            cursor.initiator = false;
            cursor.total = null;
            cursor = cursor.right;
        }

        initiator = true;
        leftDone = false;
        rightDone = false;
        leftCount = 0;
        rightCount = 0;
        total = null;

        if (isLeftMost()) {
            leftDone = true; // 左边没人，左侧计数为 0，直接完成
        } else {
            sendMessageToLeft(Message.request());
        }

        if (isRightMost()) {
            rightDone = true; // 右边没人，右侧计数为 0，直接完成
        } else {
            sendMessageToRight(Message.request());
        }

        finishIfReady(); // 若左右都已是端点（单节点链），这里立刻得到 total=1
    }

    /**
     * 收到来自「左邻居」的消息（消息整体是从左往右传来的）。
     *
     * 两种情况：
     * A) REQUEST：左边有人在问“右边有多少节点？”
     *    - 若我是最右端：右边没人了，向左回 RESPONSE(1)，表示“算上我自己共 1 个”
     *    - 否则：继续把 REQUEST 往右传，让更右边的节点去数
     *
     * B) RESPONSE：左边把计数结果送回来了（正在从左往右回传）
     *    - 若我是发起者：这是左侧最终结果，记下 leftCount，并尝试收尾
     *    - 若我不是发起者：我只是中转站，把 count+1（加上我自己）继续往右传给发起者方向
     */
    void receiveMessageFromLeft(Message m) {
        if (m.kind == Kind.REQUEST) {
            // 请求从左边过来，目标是统计「我以及我右边」这一段
            if (isRightMost()) {
                // 已经到右尽头：只贡献自己 1 个，沿原路向左返回
                sendMessageToLeft(Message.response(1));
            } else {
                // 还没到尽头：把请求继续推给右邻居
                sendMessageToRight(Message.request());
            }
            return;
        }

        // 下面是 RESPONSE：左边数完了，结果正往发起者所在方向送
        if (initiator) {
            // 发起者收到左侧回包：leftCount 就是左边节点数
            leftCount = m.count;
            leftDone = true;
            finishIfReady();
        } else {
            // 中间节点：把自己算进去（+1），再把结果继续往右传
            sendMessageToRight(Message.response(m.count + 1));
        }
    }

    /**
     * 收到来自「右邻居」的消息（消息整体是从右往左传来的）。
     * 逻辑与 receiveMessageFromLeft 对称，只是方向相反。
     *
     * A) REQUEST：右边有人在问“左边有多少节点？”
     *    - 若我是最左端：向右回 RESPONSE(1)
     *    - 否则：继续把 REQUEST 往左传
     *
     * B) RESPONSE：右边把计数结果送回来了（正在从右往左回传）
     *    - 若我是发起者：记下 rightCount，并尝试收尾
     *    - 若我不是发起者：count+1 后继续往左传给发起者方向
     */
    void receiveMessageFromRight(Message m) {
        if (m.kind == Kind.REQUEST) {
            // 请求从右边过来，目标是统计「我以及我左边」这一段
            if (isLeftMost()) {
                // 已经到左尽头：只贡献自己 1 个，沿原路向右返回
                sendMessageToRight(Message.response(1));
            } else {
                // 还没到尽头：把请求继续推给左邻居
                sendMessageToLeft(Message.request());
            }
            return;
        }

        // 下面是 RESPONSE：右边数完了，结果正往发起者所在方向送
        if (initiator) {
            // 发起者收到右侧回包：rightCount 就是右边节点数
            rightCount = m.count;
            rightDone = true;
            finishIfReady();
        } else {
            // 中间节点：把自己算进去（+1），再把结果继续往左传
            sendMessageToLeft(Message.response(m.count + 1));
        }
    }

    /**
     * 发起者在左右两侧都完成后，计算整条链长度：
     * total = 左边个数 + 右边个数 + 自己(1)
     */
    void finishIfReady() {
        if (initiator && leftDone && rightDone) {
            total = leftCount + rightCount + 1;
        }
    }
}

/** 提供建链 / 发起查询的入口，方便 demo 与测试。 */
public class NodeCalculation {
    /** 建一条有 n 个节点的双向链表，返回从头到尾的数组。 */
    public static Node[] buildChain(int n) {
        if (n <= 0) {
            return new Node[0];
        }
        Node[] nodes = new Node[n];
        for (int i = 0; i < n; i++) {
            nodes[i] = new Node();
        }
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                nodes[i].left = nodes[i - 1];
            }
            if (i < n - 1) {
                nodes[i].right = nodes[i + 1];
            }
        }
        return nodes;
    }

    /** 从指定节点发起查询，返回算出的总节点数。 */
    public static int queryFrom(Node node) {
        node.startQuery();
        return node.total;
    }

    public static void main(String[] args) {
        Node[] nodes = buildChain(5);
        // 从中间节点发起
        System.out.println(queryFrom(nodes[2])); // 期望 5
        // 从最左发起
        System.out.println(queryFrom(nodes[0])); // 期望 5
        // 从最右发起
        System.out.println(queryFrom(nodes[4])); // 期望 5
        // 单节点
        System.out.println(queryFrom(buildChain(1)[0])); // 期望 1
    }
}
