class Solution {
    public int maximumProduct(int[] nums) {
        int a = -1001, b = a, c = b;
        int x = 1001 , y = x;
        for(int n : nums){
            int preva = a, prevb = b, prevx = x;
            a = Math.max(a,n);
            b = Math.max(b,Math.min(preva,n));
            c = Math.max(c,Math.min(prevb,n));

            x = Math.min(x,n);
            y = Math.min(y,Math.max(prevx,n));
        }
        return Math.max(a*b*c, a*x*y);
    }
}