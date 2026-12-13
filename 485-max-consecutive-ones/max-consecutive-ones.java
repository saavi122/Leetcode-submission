class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int cnt = 0;
        int max = 0;
        for(int x : nums){
            if(x == 1){
                cnt++;
                max = Math.max(max,cnt);
            }
            else cnt = 0;
        }
        return max;
    }
}