package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MinHeapTest {
    @Test
    public void testInsertExtract() {
        PerformanceTracker mt = new PerformanceTracker();
        MinHeap h = new MinHeap(mt);
        h.insert(5); h.insert(3); h.insert(7); h.insert(1);
        assertEquals(1, h.extractMin());
        assertEquals(3, h.extractMin());
        assertEquals(5, h.extractMin());
        assertEquals(7, h.extractMin());
        assertNull(h.extractMin());
    }
    @Test
    public void testDecreaseKey() {
        PerformanceTracker mt = new PerformanceTracker();
        MinHeap h = new MinHeap(mt);
        h.insert(10); h.insert(20); h.insert(30);
        h.decreaseKey(2, 5); // set index 2 to 5 and sift up
        assertEquals(5, h.extractMin());
    }
}
