package algorithms;

import metrics.PerformanceTracker;
import java.util.function.IntFunction;

public class ShellSort {
    private final PerformanceTracker mt;
    public enum GapSequence { SHELL, KNUTH, SEDGEWICK }

    public ShellSort(PerformanceTracker mt) { this.mt = mt; }

    public void sort(int[] a, GapSequence seq) {
        if (a == null) throw new IllegalArgumentException("array null");
        mt.allocations++;
        int n = a.length;
        int[] gaps = generateGaps(n, seq);
        for (int g : gaps) {
            for (int i = g; i < n; i++) {
                int temp = a[i];
                mt.accesses++;
                int j = i;
                while (j >= g) {
                    mt.comparisons++;
                    mt.accesses++;
                    if (a[j - g] > temp) {
                        a[j] = a[j - g];
                        mt.accesses += 2;
                        mt.swaps++;
                        j -= g;
                    } else break;
                }
                a[j] = temp;
                mt.accesses++;
            }
        }
    }

    private int[] generateGaps(int n, GapSequence seq) {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        switch (seq) {
            case SHELL:
                for (int gap = n/2; gap > 0; gap /= 2) list.add(gap);
                break;
            case KNUTH:
                int h = 1;
                while (h < n) { h = 3*h + 1; }
                while (h > 0) { list.add(h); h = (h-1)/3; }
                break;
            case SEDGEWICK:
                int k = 0;
                while (true) {
                    int gap = (k % 2 == 0) ? (9*(1<<k) - 9*(1<<(k/2)) + 1) : (8*(1<<k) - 6*(1<<((k+1)/2)) + 1);
                    if (gap >= n) break;
                    list.add(0, gap);
                    k++;
                }
                break;
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}
