class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs,(a,b) -> Integer.compare(a[1],b[1]));
        int cnt = 0;
        int lend = Integer.MIN_VALUE;

        for(int[] cur : pairs)
        if (cur[0] > lend) {
            cnt++;
            lend = cur[1];
        }
        return cnt;
    }
}