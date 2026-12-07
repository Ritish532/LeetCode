class Solution {
    public int minimumBuckets(String hamsters) {
        char[] ch = hamsters.toCharArray();
        int count = 0 , n = ch.length;
        for(int i = 0 ; i < ch.length ; i++){
            if(ch[i] == 'H'){
                if(i > 0 && ch[i-1] == 'B') continue;
                else if(i < n-1 && ch[i+1] == '.'){
                    count++;
                    ch[i+1] = 'B';
                }
                else if(i > 0 && ch[i-1] == '.'){
                    count++;
                    ch[i-1] = 'B';
                }
                else return -1;
            }
        }
        return count;
    }
}