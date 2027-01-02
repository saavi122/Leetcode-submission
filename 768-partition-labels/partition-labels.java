class Solution {
    public List<Integer> partitionLabels(String s) {
        int n = s.length();
        List<Integer> ans = new ArrayList<>();
        int[] freq = new int[26];
        for(int i = 0; i<n; i++){
            freq[s.charAt(i)-'a'] = i;
        }
        int st = 0, e = 0;
        for(int i = 0; i<n; i++){
            int c = s.charAt(i)-'a';
            e = Math.max(e,freq[c]);
            if(i == e) {
                ans.add(e-st+1);
                st = i+1;
            }
        }
        return ans;
    }
}





