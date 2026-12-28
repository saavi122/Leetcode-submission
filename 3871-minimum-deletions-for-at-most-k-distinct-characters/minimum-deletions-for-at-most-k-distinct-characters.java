class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        List<Integer> list = new ArrayList<>();
        int ans = 0;
        for(char c : s.toCharArray()){
            freq[c-'a']++;
        }
        for(int f : freq){
            if(f > 0) list.add(f);
        }
        Collections.sort(list);
        int d = list.size()-k;
        if(d <= 0) return 0;
        for(int i = 0; i<d; i++){
            ans += list.get(i);
        }
        return ans;
    }
}