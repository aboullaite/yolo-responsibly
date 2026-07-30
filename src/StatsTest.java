import java.util.List;

/** Minimal dependency-free test runner: java src/StatsTest.java */
public final class StatsTest {

  private static int failures = 0;

  public static void main(String[] args) {
    check("mean", Stats.mean(List.of(1.0, 2.0, 3.0)), 2.0);
    check("median odd sorted", Stats.median(List.of(1.0, 2.0, 3.0)), 2.0);
    check("median unsorted", Stats.median(List.of(3.0, 1.0, 2.0)), 2.0);
    check("median even unsorted", Stats.median(List.of(4.0, 1.0, 3.0, 2.0)), 2.5);
    check("variance", Stats.variance(List.of(2.0, 2.0, 2.0)), 0.0);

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
