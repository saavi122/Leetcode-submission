class Solution {
    public int[] countBits(int n) {
        int[] arr = new int[n+1];
        arr[0] = 0;
        for(int i = 0;i<=n; i++){
            if(i%2 == 0){
                arr[i] = arr[i/2];
            }else{
                arr[i] = arr[i/2]+1;
            }
        }
        return arr;
        // if(n == 0) return new int[]{0};
        // for(int i = 0; i<=n; i++){
        //     int cnt = 0;
        //     int num = i;
        //     while(num > 0){
        //         num = num & (num-1);
        //         cnt++;
        //         // if(num%2 == 1) cnt++;
        //         // num = num/2;
        //     }
        //     arr[i] = cnt;
        // }
        // return arr;
    }
}