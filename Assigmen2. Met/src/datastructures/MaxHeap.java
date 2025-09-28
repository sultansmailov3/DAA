package datastructures;

import metrics.PerformanceTracker;
import java.util.Arrays;

public class MaxHeap {
    private int[] heap;
    private int size = 0;
    private PerformanceTracker track;

    public MaxHeap(int capacity, PerformanceTracker track) {
        heap = new int[capacity];
        this.track = track;
    }

    public void buildFromArray(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("null arr");
        heap = Arrays.copyOf(arr, arr.length);
        size = arr.length;
        for (int i = size / 2 - 1; i >= 0; i--) siftDown(i);
    }

    public void insert(int val) {
        if (size == heap.length) heap = Arrays.copyOf(heap, heap.length * 2 + 1);
        heap[size++] = val;
        track.arrayAccesses++;
        siftUp(size - 1);
    }

    public int extractMax() {
        if (size == 0) throw new IllegalStateException("empty heap");
        int res = heap[0];
        heap[0] = heap[size - 1];
        size--;
        track.arrayAccesses += 2;
        track.swaps++;
        siftDown(0);
        return res;
    }

    public void increaseKey(int idx, int newVal) {
        if (idx < 0 || idx >= size) throw new IllegalArgumentException("index");
        if (newVal < heap[idx]) throw new IllegalArgumentException("newVal smaller");
        heap[idx] = newVal;
        track.arrayAccesses++;
        siftUp(idx);
    }

    private void siftUp(int i) {
        while (i > 0) {
            int p = (i - 1) / 2;
            track.arrayAccesses += 2;
            track.comparisons++;
            if (heap[i] > heap[p]) {
                swap(i, p);
                i = p;
            } else break;
        }
    }

    private void siftDown(int i) {
        while (true) {
            int l = 2 * i + 1, r = 2 * i + 2, largest = i;
            if (l < size) {
                track.arrayAccesses++;
                track.comparisons++;
                if (heap[l] > heap[largest]) largest = l;
            }
            if (r < size) {
                track.arrayAccesses++;
                track.comparisons++;
                if (heap[r] > heap[largest]) largest = r;
            }
            if (largest != i) {
                swap(i, largest);
                i = largest;
            } else break;
        }
    }

    private void swap(int i, int j) {
        track.swaps++;
        track.arrayAccesses += 4;
        int t = heap[i];
        heap[i] = heap[j];
        heap[j] = t;
    }

    public int size() {
        return size;
    }
}
