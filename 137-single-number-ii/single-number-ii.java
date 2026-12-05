class Solution {
    public int singleNumber(int[] nums) {
        int ans = 0;
        for(int i = 0; i<= 31; i++){
            int temp = (1<<i);
            int z = 0, o = 0;
            for(int v : nums){
                if((v & temp) == 0) z++;
                else o++;
            }
            if(o % 3 == 1) ans = (ans | (temp));
        }
        return ans;
    }
}