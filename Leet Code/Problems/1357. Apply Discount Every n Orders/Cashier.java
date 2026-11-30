class Cashier
{
    int cnt=0,t=0;
    double d;
    Map<Integer,Double> map;
    public Cashier(int n, int discount, int[] products, int[] prices)
    {
        t=n;
        d=(100-discount)/100.0;
        map = new HashMap<>();
        for(int i=0;i<products.length;i++)
        {
            map.put(products[i],1.0*prices[i]);
        }
    }    
    public double getBill(int[] product, int[] amount)
    {
        double total=IntStream.range(0,product.length).mapToDouble(i->map.get(product[i])*amount[i]).sum();
        if(++cnt%t==0)
        {
            total*=d;
        }
        return Double.valueOf(String.format("%.5f",total)).doubleValue();
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
