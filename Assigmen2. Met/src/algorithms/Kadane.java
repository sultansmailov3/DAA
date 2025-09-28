package algorithms;

import metrics.PerformanceTracker;

public class Kadane {
    private PerformanceTracker track;

    public Kadane(PerformanceTracker track) {
        this.track = track;
    }

    public static class Result {
        public final int maxSum, start, end;
        public Result(int s, int e, int m) {
            start = s;
            end = e;
            maxSum = m;
        }
    }

    public Result maxSubarray(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("Input null");
        if (arr.length == 0) return new Result(-1, -1, 0);

        int maxSoFar = arr[0], maxEnding = arr[0];
        int start = 0, end = 0, s = 0;
        track.arrayAccesses++;

        for (int i = 1; i < arr.length; i++) {
            track.arrayAccesses++;
            track.comparisons++;
            if (maxEnding + arr[i] < arr[i]) {
                maxEnding = arr[i];
                s = i;
            } else {
                maxEnding = maxEnding + arr[i];
            }
            track.comparisons++;
            if (maxEnding > maxSoFar) {
                maxSoFar = maxEnding;
                start = s;
                end = i;
            }
        }
        return new Result(start, end, maxSoFar);
    }
}
