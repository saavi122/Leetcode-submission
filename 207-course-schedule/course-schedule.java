class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] p : prerequisites){
            adj.get(p[0]).add(p[1]);
        }
        Queue<Integer> q = new LinkedList<>();
        int[] indeg = new int[numCourses];
        for(int i = 0; i<numCourses; i++){
            for(int ele : adj.get(i)){
                indeg[ele]++;
            }
        }
        for(int i = 0; i<numCourses; i++){
            if(indeg[i] == 0) q.add(i);
        }
        int vis = 0;
        while(!q.isEmpty()){
            int u = q.poll();
            vis++;
            for(int nei : adj.get(u)){
                indeg[nei]--;
                if(indeg[nei] == 0) q.add(nei);
            }
        }
        return vis == numCourses;
    }
}