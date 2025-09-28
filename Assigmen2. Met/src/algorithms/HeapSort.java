package algorithms;

import metrics.PerformanceTracker;

public class HeapSort {
    private PerformanceTracker track;

    public HeapSort(PerformanceTracker track) {
        this.track = track;
    }

    public void sort(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("Input null");
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);
            heapify(arr, i, 0);
        }
    }

    private void heapify(int[] arr, int heapSize, int i) {
        int largest = i;
        while (true) {
            int l = 2 * i + 1, r = 2 * i + 2;
            if (l < heapSize) {
                track.arrayAccesses++;
                track.comparisons++;
                if (arr[l] > arr[largest]) largest = l;
            }
            if (r < heapSize) {
                track.arrayAccesses++;
                track.comparisons++;
                if (arr[r] > arr[largest]) largest = r;
            }
            if (largest != i) {
                swap(arr, i, largest);
                i = largest;
            } else break;
        }
    }

    private void swap(int[] a, int i, int j) {
        track.swaps++;
        track.arrayAccesses += 4;
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
