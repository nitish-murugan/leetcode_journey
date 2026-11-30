class Cashier {
    int count = 1;
    int n, discount;
    Map<Integer, Integer> map = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for(int i=0;i<products.length;i++) map.put(products[i], prices[i]);
    }
    
    public double getBill(int[] product, int[] amount) {
        double total = 0;
        boolean flag = false;
        for(int i=0;i<product.length;i++){
            if(count%n == 0){
                total+=(double)map.get(product[i])*amount[i];
                flag = true;
            } else{
                total+=(double)map.get(product[i])*amount[i];
            }
        }
        count = flag? 1: count+1;
        return flag? (double)total*((double)(100-discount)/(double)100) : total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */