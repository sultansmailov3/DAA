package metrics;

public class PerformanceTracker {
    public long comparisons = 0;
    public long swaps = 0;
    public long arrayAccesses = 0;

    public void reset() {
        comparisons = 0;
        swaps = 0;
        arrayAccesses = 0;
    }

    @Override
    public String toString() {
        return String.format("comparisons=%d, swaps=%d, accesses=%d",
                comparisons, swaps, arrayAccesses);
    }
}
