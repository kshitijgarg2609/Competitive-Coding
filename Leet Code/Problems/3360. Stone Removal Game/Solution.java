class Solution
{
    public boolean canAliceWin(int n)
    {
        int turn=0;
        for(int stones=10;stones<=n;n-=stones--,turn=(turn+1)%2);
        return turn!=0;
    }
}
