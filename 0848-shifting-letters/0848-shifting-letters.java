class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        StringBuilder sb = new StringBuilder(s);
        int sum = shifts[shifts.length-1];
        
        for(int i = shifts.length-2 ; i >= 0 ; i--){
            sum = (sum + shifts[i] % 26) % 26;;
            shifts[i] = sum;
        } 
        shifts[shifts.length-1] %= 26;
        for(int j = 0 ; j < sb.length() ; j++){
            char ch = (char) ('a' + (sb.charAt(j) + shifts[j] - 'a') % 26);
            sb.setCharAt(j , ch);
        }
        
        return sb.toString();
    }
}