package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShellSortTest {
    @Test
    public void testBasic() {
        PerformanceTracker mt = new PerformanceTracker();
        ShellSort s = new ShellSort(mt);
        int[] a = new int[]{5,3,1,4,2};
        s.sort(a, ShellSort.GapSequence.KNUTH);
        assertTrue(InsertionSort.isSorted(a));
    }
}
