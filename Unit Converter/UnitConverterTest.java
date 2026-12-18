import java.util.List;

/**
 * Simple assertion tests for UnitConverterSkeleton.
 * Run via: ./run.sh
 */
public class UnitConverterTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        List<String[]> facts = List.of(
            new String[] {"hour", "minute", "60"},
            new String[] {"minute", "second", "60"},
            new String[] {"meter", "centimeter", "100"}
        );
        UnitConverterSkeleton converter = new UnitConverterSkeleton(facts);

        assertEquals(7200.0, converter.convert(2, "hour", "second"), "2 hour -> second");
        assertApprox(1.0 / 60.0, converter.convert(1, "second", "minute"), "1 second -> minute");
        assertEquals(-1.0, converter.convert(1, "hour", "meter"), "hour -> meter (unreachable)");
        assertEquals(5.0, converter.convert(5, "hour", "hour"), "same unit");
        assertEquals(-1.0, converter.convert(1, "hour", "day"), "unknown target unit");
        assertEquals(1.0, converter.convert(100, "centimeter", "meter"), "100 cm -> meter");
        assertEquals(3600.0, converter.convert(1, "hour", "second"), "1 hour -> second");
        assertEquals(100.0, converter.convert(1, "meter", "centimeter"), "1 meter -> cm");
        assertEquals(-1.0, converter.convert(1, "day", "hour"), "unknown source unit");

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void assertEquals(double expected, double actual, String name) {
        if (Double.compare(expected, actual) == 0) {
            pass(name, actual);
        } else {
            fail(name, expected, actual);
        }
    }

    private static void assertApprox(double expected, double actual, String name) {
        if (Math.abs(expected - actual) < 1e-9) {
            pass(name, actual);
        } else {
            fail(name, expected, actual);
        }
    }

    private static void pass(String name, double actual) {
        passed++;
        System.out.println("PASS  " + name + "  => " + actual);
    }

    private static void fail(String name, double expected, double actual) {
        failed++;
        System.out.println("FAIL  " + name + "  expected=" + expected + " actual=" + actual);
    }
}
