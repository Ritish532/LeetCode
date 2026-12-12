class Solution {
    public ArrayList<String> list;
    public void dfs(TreeNode root , String s){
        if(root == null) return;
        s += (char) ('a' + root.val);
        if(root.left == null && root.right == null){
            System.out.println(s);
            list.add(new StringBuilder(s).reverse().toString());
            return;
        }
        dfs(root.right , s);
        dfs(root.left  , s);
        
        return;
    }
    public String smallestFromLeaf(TreeNode root) {
        list = new ArrayList<>();
        dfs(root , "");
        Collections.sort(list);
        return list.get(0);
    }
}