class ProductOfNumbers
{
    List<Integer> list;
    public ProductOfNumbers()
    {
        list=new ArrayList<>();
        list.add(1);
    }
    
    public void add(int num)
    {
        if(num==0)
        {
            list.clear();
            list.add(1);
        }
        else
        {
            list.add(num*list.getLast());
        }
    }
    
    public int getProduct(int k)
    {
        int res=0;
        if(k<list.size())
        {
            res=list.getLast()/list.get(list.size()-k-1);
        }
        return res;
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */
