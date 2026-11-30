class Cashier {
    public HashMap<Integer,Integer> map;
    public int discount;
    public int n;
    public int cust;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        map = new HashMap<>();
        for(int i = 0 ; i < products.length ; i++){
            map.put(products[i] , prices[i]);
        }
        this.n = n;
        this.discount = discount;
        cust = 0;
    }
    public double getBill(int[] product, int[] amount) {
        cust++;
        int sum = 0;
        for(int i = 0 ; i < product.length ; i++)
            sum += (map.get(product[i]) * amount[i]);       
        return (cust % n == 0)? sum *((100-discount) / 100.0) : sum;
    }
}