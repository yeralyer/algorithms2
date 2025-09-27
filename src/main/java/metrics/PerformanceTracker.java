package metrics;

public class PerformanceTracker {
    public long comparisons = 0;
    public long swaps = 0;
    public long accesses = 0;
    public long allocations = 0;

    public void reset() {
        comparisons = swaps = accesses = allocations = 0;
    }

    @Override
    public String toString() {
        return String.format("comparisons=%d, swaps=%d, accesses=%d, allocations=%d",
                comparisons, swaps, accesses, allocations);
    }
}
