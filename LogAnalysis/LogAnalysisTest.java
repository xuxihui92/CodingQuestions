import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Assertion tests for LogAnalysis.
 * Run via: ./run.sh
 */
public class LogAnalysisTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        LogAnalysis analyzer = new LogAnalysis();

        String[] logs = {
            "2026-12-16T10:00:01 10.0.0.1 GET /api 200 12",
            "2026-12-16T10:00:02 10.0.0.2 POST /login 500 30",
            "bad line",
            "2026-12-16T10:00:03 10.0.0.1 GET /api 404 8",
            "2026-12-16T10:00:04 10.0.0.2 GET /api 503 20"
        };
        LogAnalysis.Result result = analyzer.analyze(logs);

        assertEquals(1, result.statusCounts.getOrDefault(200, 0), "status 200 count");
        assertEquals(1, result.statusCounts.getOrDefault(404, 0), "status 404 count");
        assertEquals(1, result.statusCounts.getOrDefault(500, 0), "status 500 count");
        assertEquals(1, result.statusCounts.getOrDefault(503, 0), "status 503 count");
        assertEquals(4, result.statusCounts.size(), "status map size");
        assertEquals(2, result.ipCounts.getOrDefault("10.0.0.1", 0), "ip 10.0.0.1 count");
        assertEquals(2, result.ipCounts.getOrDefault("10.0.0.2", 0), "ip 10.0.0.2 count");
        assertIn(result.topIp, new HashSet<>(Arrays.asList("10.0.0.1", "10.0.0.2")),
            "topIp when tied");
        assertApprox(0.5, result.fiveXxRatio, "fiveXxRatio on sample");

        LogAnalysis.Result empty = analyzer.analyze(new String[] {});
        assertTrue(empty.statusCounts.isEmpty(), "empty logs: statusCounts");
        assertEquals("", empty.topIp, "empty logs: topIp");
        assertApprox(0.0, empty.fiveXxRatio, "empty logs: fiveXxRatio");

        LogAnalysis.Result nullLogs = analyzer.analyze(null);
        assertTrue(nullLogs.statusCounts.isEmpty(), "null logs: statusCounts");

        String[] messy = {
            null,
            "   ",
            "only five tokens here 1 2 3",
            "2026-12-16T10:00:01 10.0.0.9 GET /x notANumber 1",
            "2026-12-16T10:00:01 10.0.0.9 GET /x 200 1",
            "2026-12-16T10:00:01 10.0.0.9 GET /x 200 1",
            "2026-12-16T10:00:01 10.0.0.8 GET /x 499 1"
        };
        LogAnalysis.Result messyResult = analyzer.analyze(messy);
        assertEquals(2, messyResult.statusCounts.getOrDefault(200, 0), "skip bad lines: 200");
        assertEquals(1, messyResult.statusCounts.getOrDefault(499, 0), "skip bad lines: 499");
        assertEquals("10.0.0.9", messyResult.topIp, "topIp clear winner");
        assertApprox(0.0, messyResult.fiveXxRatio, "no 5xx in messy set");

        String[] only5xx = {
            "2026-12-16T10:00:01 1.1.1.1 GET /a 500 1",
            "2026-12-16T10:00:02 1.1.1.1 GET /a 599 1"
        };
        assertApprox(1.0, analyzer.analyze(only5xx).fiveXxRatio, "all 5xx ratio");

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void assertEquals(int expected, int actual, String name) {
        if (expected == actual) {
            pass(name, String.valueOf(actual));
        } else {
            fail(name, String.valueOf(expected), String.valueOf(actual));
        }
    }

    private static void assertEquals(String expected, String actual, String name) {
        if (expected.equals(actual)) {
            pass(name, actual);
        } else {
            fail(name, expected, actual);
        }
    }

    private static void assertTrue(boolean actual, String name) {
        if (actual) {
            pass(name, "true");
        } else {
            fail(name, "true", "false");
        }
    }

    private static void assertApprox(double expected, double actual, String name) {
        if (Math.abs(expected - actual) < 1e-9) {
            pass(name, String.valueOf(actual));
        } else {
            fail(name, String.valueOf(expected), String.valueOf(actual));
        }
    }

    private static void assertIn(String actual, Set<String> allowed, String name) {
        if (allowed.contains(actual)) {
            pass(name, actual);
        } else {
            fail(name, allowed.toString(), actual);
        }
    }

    private static void pass(String name, String actual) {
        passed++;
        System.out.println("PASS  " + name + "  => " + actual);
    }

    private static void fail(String name, String expected, String actual) {
        failed++;
        System.out.println("FAIL  " + name + "  expected=" + expected + " actual=" + actual);
    }
}
