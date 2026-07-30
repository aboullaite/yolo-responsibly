import java.util.List;

/**
 * Tests for a Percentiles class that does not exist yet (nearest-rank method):
 * p(values, q) returns sorted[ceil(q/100 * n) - 1].
 * Run with: java src/PercentilesTest.java
 */
public final class PercentilesTest {

  private static int failures = 0;

  public static void main(String[] args) {
    List<Double> values = List.of(35.0, 15.0, 50.0, 20.0, 40.0);

    check("p25", Percentiles.p(values, 25), 20.0);
    check("p50", Percentiles.p(values, 50), 35.0);
    check("p90", Percentiles.p(values, 90), 50.0);
    check("p100", Percentiles.p(values, 100), 50.0);

    boolean threw = false;
    try {
      Percentiles.p(List.of(), 50);
    } catch (IllegalArgumentException e) {
      threw = true;
    }
    if (!threw) {
      System.out.println("FAIL empty list should throw IllegalArgumentException");
      failures++;
    } else {
      System.out.println("ok   empty list throws");
    }

    if (failures > 0) {
      System.out.println("FAILED (" + failures + " failures)");
      System.exit(1);
    }
    System.out.println("OK (5 tests)");
  }

  private static void check(String name, double actual, double expected) {
    if (Math.abs(actual - expected) > 1e-9) {
      System.out.println("FAIL " + name + ": expected " + expected + " but was " + actual);
      failures++;
    } else {
      System.out.println("ok   " + name);
    }
  }
}
