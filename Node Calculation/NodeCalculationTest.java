/**
 * Assertion tests for NodeCalculation / Node chain counting.
 * Run via: ./run.sh
 */
public class NodeCalculationTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        // single node
        assertEquals(1, NodeCalculation.queryFrom(NodeCalculation.buildChain(1)[0]),
            "single node");

        // two nodes, query from each end
        Node[] two = NodeCalculation.buildChain(2);
        assertEquals(2, NodeCalculation.queryFrom(two[0]), "two nodes from left");
        two = NodeCalculation.buildChain(2);
        assertEquals(2, NodeCalculation.queryFrom(two[1]), "two nodes from right");

        // five nodes from middle / ends
        Node[] five = NodeCalculation.buildChain(5);
        assertEquals(5, NodeCalculation.queryFrom(five[2]), "five from middle");
        five = NodeCalculation.buildChain(5);
        assertEquals(5, NodeCalculation.queryFrom(five[0]), "five from left");
        five = NodeCalculation.buildChain(5);
        assertEquals(5, NodeCalculation.queryFrom(five[4]), "five from right");
        five = NodeCalculation.buildChain(5);
        assertEquals(5, NodeCalculation.queryFrom(five[1]), "five from index 1");
        five = NodeCalculation.buildChain(5);
        assertEquals(5, NodeCalculation.queryFrom(five[3]), "five from index 3");

        // longer chain
        Node[] ten = NodeCalculation.buildChain(10);
        assertEquals(10, NodeCalculation.queryFrom(ten[0]), "ten from left");
        ten = NodeCalculation.buildChain(10);
        assertEquals(10, NodeCalculation.queryFrom(ten[9]), "ten from right");
        ten = NodeCalculation.buildChain(10);
        assertEquals(10, NodeCalculation.queryFrom(ten[5]), "ten from middle");

        // initiator fields after success
        Node[] three = NodeCalculation.buildChain(3);
        Node mid = three[1];
        mid.startQuery();
        assertEquals(3, mid.total, "three: total");
        assertEquals(1, mid.leftCount, "three: leftCount from mid");
        assertEquals(1, mid.rightCount, "three: rightCount from mid");
        assertTrue(mid.leftDone && mid.rightDone, "three: both sides done");

        Node[] three2 = NodeCalculation.buildChain(3);
        Node left = three2[0];
        left.startQuery();
        assertEquals(3, left.total, "three from left: total");
        assertEquals(0, left.leftCount, "three from left: leftCount");
        assertEquals(2, left.rightCount, "three from left: rightCount");

        // same chain, multiple queries from different nodes
        Node[] reused = NodeCalculation.buildChain(5);
        assertEquals(5, NodeCalculation.queryFrom(reused[2]), "reuse chain: middle");
        assertEquals(5, NodeCalculation.queryFrom(reused[0]), "reuse chain: left after middle");
        assertEquals(5, NodeCalculation.queryFrom(reused[4]), "reuse chain: right after left");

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

    private static void assertTrue(boolean actual, String name) {
        if (actual) {
            passed++;
            System.out.println("PASS  " + name + "  => true");
        } else {
            failed++;
            System.out.println("FAIL  " + name + "  expected=true actual=false");
        }
    }
}
