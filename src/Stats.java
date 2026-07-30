import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Tiny stats helpers for the demo. */
public final class Stats {

  private Stats() {}

  public static double mean(List<Double> values) {
    if (values.isEmpty()) {
      throw new IllegalArgumentException("mean of empty list");
    }
    return values.stream().mapToDouble(Double::doubleValue).sum() / values.size();
  }

  public static double median(List<Double> values) {
    if (values.isEmpty()) {
      throw new IllegalArgumentException("median of empty list");
    }
    List<Double> sorted = new ArrayList<>(values);
    Collections.sort(sorted);
    int n = sorted.size();
    int mid = n / 2;
    if (n % 2 == 1) {
      return sorted.get(mid);
    }
    return (sorted.get(mid - 1) + sorted.get(mid)) / 2;
  }

  public static double variance(List<Double> values) {
    double m = mean(values);
    return values.stream().mapToDouble(v -> (v - m) * (v - m)).sum() / values.size();
  }
}
