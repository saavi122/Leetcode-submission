class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes,(a,b) -> Integer.compare(b[1],a[1])); 
        int box = 0;
        for(int[] b : boxTypes){
        if(truckSize >= b[0]){
            box += b[0] * b[1];
            truckSize -= b[0];
        }else{
            box += truckSize * b[1];
            break;
        }
        }
        return box;
    }
}