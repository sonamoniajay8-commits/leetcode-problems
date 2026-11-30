class Cashier {
    int[] p;
    int n, d, c;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.d = discount;
        this.p = new int[201];
        for (int i = 0; i < products.length; i++) p[products[i]] = prices[i];
        
    }
    
    public double getBill(int[] product, int[] amount) {
        c++;
        long b = 0;
        for (int i = 0; i < product.length; i++) b += (long) p[product[i]] * amount[i];
        return c % n == 0 ? b * ((100.0 - d) / 100.0) : (double) b;
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */