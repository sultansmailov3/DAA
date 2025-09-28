package cli;

import metrics.PerformanceTracker;
import algorithms.SelectionSort;
import algorithms.HeapSort;
import algorithms.Kadane;
import datastructures.MaxHeap;

public class App {
    public static void main(String[] args) {
        PerformanceTracker tracker = new PerformanceTracker();

        int[] arr1 = {5, 2, 9, 1, 5, 6};
        new SelectionSort(tracker).sort(arr1);
        System.out.print("SelectionSort: ");
        for (int x : arr1) System.out.print(x + " ");
        System.out.println();
        System.out.println(tracker);
        tracker.reset();

        int[] arr2 = {5, 2, 9, 1, 5, 6};
        new HeapSort(tracker).sort(arr2);
        System.out.print("HeapSort: ");
        for (int x : arr2) System.out.print(x + " ");
        System.out.println();
        System.out.println(tracker);
        tracker.reset();

        int[] arr3 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        Kadane.Result result = new Kadane(tracker).maxSubarray(arr3);
        System.out.println("Kadane: maxSum=" + result.maxSum +
                " from index " + result.start + " to " + result.end);
        tracker.reset();

        MaxHeap heap = new MaxHeap(10, tracker);
        heap.insert(10);
        heap.insert(4);
        heap.insert(15);
        heap.insert(20);
        System.out.println("ExtractMax: " + heap.extractMax());
        System.out.println("ExtractMax: " + heap.extractMax());
    }
}
