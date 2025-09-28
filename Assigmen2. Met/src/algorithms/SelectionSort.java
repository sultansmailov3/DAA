package algorithms;

import metrics.PerformanceTracker;

public class SelectionSort {
    private PerformanceTracker track;

    public SelectionSort(PerformanceTracker track) {
        this.track = track;
    }

    public void sort(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("Input array is null");
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            boolean swapped = false;
            for (int j = i + 1; j < n; j++) {
                track.arrayAccesses += 2;
                track.comparisons++;
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                swap(arr, i, minIdx);
                swapped = true;
            }
            if (!swapped) break;
        }
    }

    private void swap(int[] a, int i, int j) {
        track.swaps++;
        track.arrayAccesses += 4;
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
}
