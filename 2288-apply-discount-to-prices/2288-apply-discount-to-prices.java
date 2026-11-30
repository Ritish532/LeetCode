class Solution {
    public String discountPrices(String sent, int discount) {
        StringBuilder s = new StringBuilder();
        int i = 0 ;
        while(i < sent.length()){
            if(sent.charAt(i) == '$' && (i == 0 || sent.charAt(i-1) == ' ')){
                DecimalFormat df = new DecimalFormat("0.00");
                StringBuilder l = new StringBuilder();
                s.append("$");
                i++;
                boolean valid = true;
                while(i < sent.length() && sent.charAt(i) != ' '){
                    if(!Character.isDigit(sent.charAt(i))) valid = false;
                    l.append(sent.charAt(i++));
                }
                if(!l.isEmpty() && valid){
                    double a = Long.parseLong(l.toString());
                    a = a * ((100-discount) / 100.00);
                    s.append(df.format(a));
                }
                else s.append(l);
            }
            else{
                s.append(sent.charAt(i++));
            }
        }
        return s.toString();
    }
}