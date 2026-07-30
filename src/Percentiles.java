import java.util.List;

/**
 * Implements percentile calculation using the nearest-rank method.
 * p(values, q) returns sorted[ceil(q/100 * n) - 1].
 */
public final class Percentiles {

  private Percentiles() {}

  public static double p(List<Double> values, double q) {
    if (values == null || values.isEmpty()) {
      throw new IllegalArgumentException("Percentile calculation requires non-empty list.");
    }
    if (q < 0 || q > 100) {
        throw new IllegalArgumentException("Percentile must be between 0 and 100.");
    }

    List<Double> sortedValues = Stats.getSortedCopy(values);
    int n = sortedValues.size();

    // Nearest-rank method: index = ceil(q/100 * n) - 1
    // Since we are dealing with doubles and Math.ceil, we must handle integer conversion carefully.
    // The index must be 0-based.

    double rank = (q / 100.0) * n;
    // Equivalent to Math.ceil(rank) - 1 for 0-based indexing.
    // If rank is 0.0, ceil(0.0) = 0, index = -1 (which is wrong for n>0).
    // If q=0, rank=0, we expect the first element (index 0).
    // The formula implies q>0 for a meaningful index > 0.

    // Let's stick to the formula provided: sorted[ceil(q/100 * n) - 1].
    // If q=25, n=5: rank = 1.25. ceil(1.25) = 2. Index = 2 - 1 = 1. (20.0 in the example)
    // If q=50, n=5: rank = 2.5. ceil(2.5) = 3. Index = 3 - 1 = 2. (35.0 in the example)
    // If q=100, n=5: rank = 5.0. ceil(5.0) = 5. Index = 5 - 1 = 4. (50.0 in the example)

    // Special handling for q=0 if necessary, although test cases don't specify it.
    if (rank == 0.0) {
        return sortedValues.get(0); // For q=0, rank is 0, ceil is 0, index is -1. We assume index 0.
    }

    int index = (int) Math.ceil(rank) - 1;

    // Ensure index is within bounds [0, n-1]
    if (index < 0) {
        index = 0;
    } else if (index >= n) {
        index = n - 1;
    }

    return sortedValues.get(index);
  }
}