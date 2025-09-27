package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InsertionSortTest {
    @Test
    public void testEmpty() {
        PerformanceTracker mt = new PerformanceTracker();
        InsertionSort s = new InsertionSort(mt);
        int[] a = new int[0];
        s.sort(a);
        assertArrayEquals(new int[0], a);
    }
    @Test
    public void testSingle() {
        PerformanceTracker mt = new PerformanceTracker();
        InsertionSort s = new InsertionSort(mt);
        int[] a = new int[]{5};
        s.sort(a);
        assertArrayEquals(new int[]{5}, a);
    }
    @Test
    public void testSorted() {
        PerformanceTracker mt = new PerformanceTracker();
        InsertionSort s = new InsertionSort(mt);
        int[] a = new int[]{1,2,3,4,5};
        s.sort(a);
        assertTrue(InsertionSort.isSorted(a));
    }
    @Test
    public void testRandom() {
        PerformanceTracker mt = new PerformanceTracker();
        InsertionSort s = new InsertionSort(mt);
        int[] a = new int[]{3,1,4,1,5,9,2,6,5};
        s.sort(a);
        assertTrue(InsertionSort.isSorted(a));
    }
}
