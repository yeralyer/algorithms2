package algorithms;

import metrics.PerformanceTracker;
import java.util.Arrays;

public class InsertionSort {
    private final PerformanceTracker mt;

    public InsertionSort(PerformanceTracker mt) { this.mt = mt; }

    public void sort(int[] a) {
        if (a == null) throw new IllegalArgumentException("array null");
        mt.allocations++; // tracking
        int n = a.length;
        for (int i = 1; i < n; i++) {
            int key = a[i];
            mt.accesses++;
            int j = i - 1;
            // optimization: use binary search to find insertion point for nearly-sorted arrays
            int insertPos = binarySearch(a, 0, j, key);
            // shift elements right
            for (int k = j; k >= insertPos; k--) {
                a[k+1] = a[k];
                mt.accesses += 2;
                mt.swaps++;
            }
            a[insertPos] = key;
            mt.accesses++;
        }
    }

    // binary search to find insertion index in a[low..high] for key (stable)
    private int binarySearch(int[] a, int low, int high, int key) {
        while (low <= high) {
            int mid = low + ((high - low) >>> 1);
            mt.accesses++;
            mt.comparisons++;
            if (a[mid] <= key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }

    // simple correctness helper
    public static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i-1] > a[i]) return false;
        return true;
    }
}
