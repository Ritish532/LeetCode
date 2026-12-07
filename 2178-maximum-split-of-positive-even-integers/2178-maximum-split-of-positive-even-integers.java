class Solution {
    public List<Long> maximumEvenSplit(long finalSum) {
        List<Long> ans = new ArrayList<>();
        long i = 2;
        if(finalSum % 2 != 0) return ans;

        while(finalSum >= i + (i+2)){
            ans.add(i);
            finalSum -= i;
            i+=2;
        }
        ans.add(finalSum);
        return ans;
    }
}