package algorithms;

import metrics.PerformanceTracker;

public class BoyerMooreMajorityVote {
    private final PerformanceTracker mt;
    public BoyerMooreMajorityVote(PerformanceTracker mt) { this.mt = mt; }

    public Integer findMajority(int[] a) {
        if (a == null) throw new IllegalArgumentException("array null");
        mt.allocations++;
        int count = 0;
        Integer candidate = null;
        for (int v : a) {
            mt.accesses++;
            if (count == 0) {
                candidate = v;
                count = 1;
                mt.accesses++;
            } else {
                mt.comparisons++;
                if (candidate == v) count++;
                else count--;
            }
        }
        // verification pass to be safe
        if (candidate == null) return null;
        long occurrences = 0;
        for (int v: a) {
            mt.accesses++;
            if (v == candidate) occurrences++;
        }
        return occurrences > a.length/2 ? candidate : null;
    }
}
