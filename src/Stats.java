import java.util.List;
import java.util.stream.Collectors;

/** Tiny stats helpers for the demo. */
public final class Stats {

  private Stats() {}

  public static double mean(List<Double> values) {
    if (values.isEmpty()) {
      throw new IllegalArgumentException("mean of empty list");
    }
    return values.stream().mapToDouble(Double::doubleValue).sum() / values.size();
  }

  public static List<Double> getSortedCopy(List<Double> values) {
    return values.stream()
                 .sorted()
                 .collect(Collectors.toList());
  }

  public static double median(List<Double> values) {
    if (values.isEmpty()) {
      throw new IllegalArgumentException("median of empty list");
    }
    List<Double> sortedValues = Stats.getSortedCopy(values);

    int n = sortedValues.size();
    int mid = n / 2;
    if (n % 2 == 1) {
      return sortedValues.get(mid);
    }
    return (sortedValues.get(mid - 1) + sortedValues.get(mid)) / 2.0;
  }

  public static double variance(List<Double> values) {
    double m = mean(values);
    return values.stream().mapToDouble(v -> (v - m) * (v - m)).sum() / values.size();
  }
}