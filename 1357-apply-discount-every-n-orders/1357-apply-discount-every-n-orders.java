class Cashier {
    static int cnt;
    int n;
    int discount;
    static HashMap<Integer,Integer> log;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        log=new HashMap<>();
        for(int i=0;i<products.length;i++){
            log.put(products[i],prices[i]);
        }
        cnt=0;
    }
    
    public double getBill(int[] product, int[] amount) {
        cnt++;
        double price=0;
        for(int i=0;i<product.length;i++){
            price+=(log.get(product[i])*amount[i]);
        }
        if(cnt%n==0){
            return price*((double)(100-discount)/100);
        }
        return price;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */