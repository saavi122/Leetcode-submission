class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Stack<Integer> stk = new Stack<>();
        int[] arr = new int[n];
        for(int i = 0; i<n; i++){
            while(!stk.isEmpty() && temperatures[i] > temperatures[stk.peek()]){
                int prev = stk.pop();
                arr[prev] = i-prev;
            }
            stk.push(i);
        }
        return arr;
    }
}