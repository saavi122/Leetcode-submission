import java.util.PriorityQueue;

class Solution {
    public int findLongestChain(int[][] pairs) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[0], b[0]);
        });
        for (int[] pair : pairs) {
            pq.offer(pair);
        }
        int count = 0;
        int lastEnd = Integer.MIN_VALUE;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            if (curr[0] > lastEnd) {
                count++;
                lastEnd = curr[1];
            }
        }
        return count;
    }
}