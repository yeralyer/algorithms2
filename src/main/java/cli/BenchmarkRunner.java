package cli;

import algorithms.*;
import metrics.PerformanceTracker;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class BenchmarkRunner {
    public static void main(String[] args) throws Exception {
        int n = 10000;
        if (args.length > 0) n = Integer.parseInt(args[0]);
        int[] sizes = new int[] { Math.max(10, n/10), n, n*5 };
        FileWriter csv = new FileWriter("benchmark_results.csv");
        csv.write("algorithm,size,time_ms,comparisons,swaps,accesses,allocations,correct\n");
        Random rnd = new Random(42);
        for (int size : sizes) {
            int[] arr = rnd.ints(size, 0, size).toArray();
            // InsertionSort
            PerformanceTracker mt = new PerformanceTracker();
            int[] copy = Arrays.copyOf(arr, arr.length);
            long t0 = System.currentTimeMillis();
            new InsertionSort(mt).sort(copy);
            long t1 = System.currentTimeMillis();
            csv.write(String.format("InsertionSort,%d,%d,%s,%s,%s,%s,%b\n",
                size, t1-t0, mt.comparisons, mt.swaps, mt.accesses, mt.allocations, InsertionSort.isSorted(copy)));
            // ShellSort
            mt = new PerformanceTracker();
            copy = Arrays.copyOf(arr, arr.length);
            t0 = System.currentTimeMillis();
            new ShellSort(mt).sort(copy, ShellSort.GapSequence.KNUTH);
            t1 = System.currentTimeMillis();
            csv.write(String.format("ShellSort(Knuth),%d,%d,%s,%s,%s,%s,%b\n",
                size, t1-t0, mt.comparisons, mt.swaps, mt.accesses, mt.allocations, InsertionSort.isSorted(copy)));
            // Boyer-Moore
            mt = new PerformanceTracker();
            copy = Arrays.copyOf(arr, arr.length);
            t0 = System.currentTimeMillis();
            Integer maj = new BoyerMooreMajorityVote(mt).findMajority(copy);
            t1 = System.currentTimeMillis();
            csv.write(String.format("BoyerMoore,%d,%d,%s,%s,%s,%s,%b\n",
                size, t1-t0, mt.comparisons, mt.swaps, mt.accesses, mt.allocations, maj == null || maj instanceof Integer));
            // MinHeap: insert all then extract
            mt = new PerformanceTracker();
            int[] copy2 = Arrays.copyOf(arr, arr.length);
            t0 = System.currentTimeMillis();
            MinHeap h = new MinHeap(mt);
            for (int v : copy2) h.insert(v);
            int prev = -1;
            boolean ok = true;
            for (int i = 0; i < copy2.length; i++) {
                Integer m = h.extractMin();
                if (m == null) { ok = false; break; }
                if (i>0 && m < prev) ok = false;
                prev = m;
            }
            t1 = System.currentTimeMillis();
            csv.write(String.format("MinHeap,%d,%d,%s,%s,%s,%s,%b\n",
                size, t1-t0, mt.comparisons, mt.swaps, mt.accesses, mt.allocations, ok));
        }
        csv.close();
        System.out.println("Benchmark finished. File:");
    }
}
