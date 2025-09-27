package algorithms;

import metrics.PerformanceTracker;
import java.util.ArrayList;
import java.util.List;

public class MinHeap {
    private final PerformanceTracker mt;
    private final List<Integer> heap;

    public MinHeap(PerformanceTracker mt) {
        this.mt = mt;
        this.heap = new ArrayList<>();
        mt.allocations++;
    }

    public int size() { return heap.size(); }

    public void insert(int val) {
        heap.add(val);
        mt.accesses++;
        mt.allocations++;
        siftUp(heap.size() - 1);
    }

    public Integer extractMin() {
        if (heap.isEmpty()) return null;
        int min = heap.get(0);
        int last = heap.remove(heap.size() - 1);
        mt.accesses += 2;
        if (!heap.isEmpty()) {
            heap.set(0, last);
            mt.accesses++;
            siftDown(0);
        }
        return min;
    }

    public void decreaseKey(int index, int newValue) {
        if (index < 0 || index >= heap.size()) throw new IndexOutOfBoundsException();
        mt.accesses++;
        if (newValue > heap.get(index)) throw new IllegalArgumentException("newValue > current");
        heap.set(index, newValue);
        mt.accesses++;
        siftUp(index);
    }

    public void merge(MinHeap other) {
        for (int v : other.heap) {
            heap.add(v);
            mt.accesses++;
            mt.allocations++;
        }
        // heapify bottom-up
        for (int i = heap.size()/2 - 1; i >= 0; i--) siftDown(i);
    }

    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            mt.comparisons++;
            mt.accesses += 2;
            if (heap.get(parent) <= heap.get(i)) break;
            // swap
            int tmp = heap.get(parent);
            heap.set(parent, heap.get(i));
            heap.set(i, tmp);
            mt.swaps += 1;
            mt.accesses += 4;
            i = parent;
        }
    }

    private void siftDown(int i) {
        int n = heap.size();
        while (true) {
            int left = 2*i + 1;
            int right = 2*i + 2;
            int smallest = i;
            if (left < n) {
                mt.comparisons++;
                mt.accesses++;
                if (heap.get(left) < heap.get(smallest)) smallest = left;
            }
            if (right < n) {
                mt.comparisons++;
                mt.accesses++;
                if (heap.get(right) < heap.get(smallest)) smallest = right;
            }
            if (smallest == i) break;
            int tmp = heap.get(i);
            heap.set(i, heap.get(smallest));
            heap.set(smallest, tmp);
            mt.swaps++;
            mt.accesses += 4;
            i = smallest;
        }
    }
}
