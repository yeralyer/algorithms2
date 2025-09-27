package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoyerMooreTest {
    @Test
    public void testMajority() {
        PerformanceTracker mt = new PerformanceTracker();
        BoyerMooreMajorityVote b = new BoyerMooreMajorityVote(mt);
        int[] a = new int[]{1,2,1,1,3,1,1};
        Integer maj = b.findMajority(a);
        assertEquals(1, maj);
    }
    @Test
    public void testNoMajority() {
        PerformanceTracker mt = new PerformanceTracker();
        BoyerMooreMajorityVote b = new BoyerMooreMajorityVote(mt);
        int[] a = new int[]{1,2,3,4,5};
        Integer maj = b.findMajority(a);
        assertNull(maj);
    }
}
