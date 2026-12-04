class Solution {
    public List<List<Integer>> ans;
    public void dfs(int i , int[][] graph , List<Integer> a){
        if(i == graph.length-1){
            List<Integer> l = new ArrayList<>();
            for(int k = 0 ; k < a.size() ; k++) l.add(a.get(k));
            ans.add(l);
            return;
        }
        for(int ele : graph[i]){
            a.add(ele);
            dfs(ele , graph , a);
            a.remove(a.size()-1);
        }
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        ans = new ArrayList<>();
        for(int ele : graph[0]){
            List<Integer> a = new ArrayList<>();
            a.add(0);
            a.add(ele);
            dfs(ele , graph , a);
        }
        return ans;
   }
}