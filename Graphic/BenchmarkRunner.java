package cli;

import algorithms.HeapSort;
import algorithms.SelectionSort;
import metrics.PerformanceTracker;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {
    private static final Random random = new Random();

    private static int[] generateRandomArray(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(1_000_000);
        }
        return arr;
    }

    private static long benchmarkHeap(int[] arr, PerformanceTracker tracker) {
        long start = System.nanoTime();
        new HeapSort(tracker).sort(arr);
        return (System.nanoTime() - start) / 1_000_000; // ms
    }

    private static long benchmarkSelection(int[] arr, PerformanceTracker tracker) {
        long start = System.nanoTime();
        new SelectionSort(tracker).sort(arr);
        return (System.nanoTime() - start) / 1_000_000; // ms
    }

    public static void main(String[] args) {
        int[] sizes = {100, 1000, 5000, 10000, 20000};
        PerformanceTracker tracker = new PerformanceTracker();

        try (FileWriter writer = new FileWriter("benchmark_results.csv")) {
            writer.write("n,algorithm,time_ms\n");

            for (int n : sizes) {
                int[] arr1 = generateRandomArray(n);
                int[] arr2 = Arrays.copyOf(arr1, arr1.length);

                long heapTime = benchmarkHeap(arr1, tracker);
                writer.write(n + ",HeapSort," + heapTime + "\n");
                System.out.printf("HeapSort n=%d: %d ms%n", n, heapTime);
                tracker.reset();

                long selTime = benchmarkSelection(arr2, tracker);
                writer.write(n + ",SelectionSort," + selTime + "\n");
                System.out.printf("SelectionSort n=%d: %d ms%n", n, selTime);
                tracker.reset();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
