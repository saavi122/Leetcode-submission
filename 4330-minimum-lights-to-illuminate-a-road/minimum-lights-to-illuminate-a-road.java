class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];
        Arrays.fill(diff,0);
        for(int i = 0; i<n; i++){
            if(lights[i] > 0){
                int l = Math.max(0,i-lights[i]);
                int r = Math.min(n-1, i+lights[i]);
                diff[l] += 1;
                if(r+1 < n){
                    diff[r+1] -= 1;
                }
            }
        }
        int cnt = 0;
        int cursum = 0;
        for(int i = 0; i<n; i++){
            cursum += diff[i];
            if(cursum == 0){
                cnt++;
                cursum += 1;
                int r = Math.min(n-1,i+2);
                if(r+1 < n){
                    diff[r+1] -= 1;
                }
            }
        }
        return cnt;
    }
}