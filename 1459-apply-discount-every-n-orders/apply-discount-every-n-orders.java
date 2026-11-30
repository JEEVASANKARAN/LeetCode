class Cashier {
    int customerCount = 0;
    int n;
    int discount;
    Map<Integer, Integer> map =  new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for(int i = 0; i < products.length; i++) map.put(products[i], prices[i]);
    }
    
    public double getBill(int[] product, int[] amount) {
        customerCount += 1;

        double bill = 0;

        for(int i = 0; i < product.length; i++){
            bill = bill + (map.get(product[i]) * amount[i]);
        }

        if(customerCount == n){
            bill = bill * ((100 - discount) / (double) 100);
            customerCount = 0;
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */