class Solution
{
    public int minimumAverageDifference(int[] nums)
    {
        long indx=-1,d=Integer.MAX_VALUE;
        long lcnt=0,rcnt=nums.length,lsum=0,rsum=Arrays.stream(nums).mapToLong(num->(long)num).sum();
        for(int i=0;i<nums.length;i++)
        {
            lcnt++;
            rcnt--;
            lsum+=nums[i];
            rsum-=nums[i];
            long l_avg=(lcnt!=0)?(lsum/lcnt):0L;
            long r_avg=(rcnt!=0)?(rsum/rcnt):0L;
            if(Math.abs(l_avg-r_avg)<d)
            {
                d=Math.abs(l_avg-r_avg);
                indx=i;
            }
        }
        return (int)indx;
    }
}
