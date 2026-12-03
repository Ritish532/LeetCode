class Solution {
    public boolean chck(char[] t , String s , int i){
        boolean flag = false;
        for(int j = 0 ; j < s.length() ; j++){
            if(t[i+j] == '?') continue;
            if(t[i+j] != s.charAt(j)) return false;
            flag = true;
        }
        return flag;
    }
    public int[] movesToStamp(String stamp, String target) {
        char[] t = target.toCharArray();
        int n = t.length , m = stamp.length() , count = 0;
        List<Integer> ans = new ArrayList<>();
        while(n > count){
            boolean flag = false;
            for(int i = 0; i <= n-m ; i++){
                if(chck(t , stamp , i)){
                    for(int j = 0;  j < m ; j++){
                        if(t[i+j] != '?'){
                            t[i+j] = '?';
                            count++;
                        }
                    }
                    ans.add(i);
                    flag = true;
                }
            }
            if(!flag) return new int[0];
        }
        Collections.reverse(ans);
        int[] a = new int[ans.size()];
        for(int i = 0 ; i < a.length ; i++) a[i] = ans.get(i);
        return a;
    }
}