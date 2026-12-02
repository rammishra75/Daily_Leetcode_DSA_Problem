class Cashier {
    int n;
    int disc;
    Map<Integer, Integer> price = new HashMap<>();
    int customer = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.disc = discount;
        for(int i = 0; i < products.length; i++) price.put(products[i], prices[i]);
    }
    
    public double getBill(int[] product, int[] amount) {
        customer++;
        long bill = 0;
        for(int j = 0; j < product.length; j++) bill += price.get(product[j]) * amount[j];
        if(customer % n == 0) return bill * (100 - disc) / 100.0;
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */