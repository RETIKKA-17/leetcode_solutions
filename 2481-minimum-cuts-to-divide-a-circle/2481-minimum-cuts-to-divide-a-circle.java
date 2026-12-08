class Solution {
    public int numberOfCuts(int n) {
        int i;
        if(n==1)
        {
            return 0;
        }
        if(n%2==0)
        {
            i=n/2;
            return i;
        }
        else
        {
            return n;
        }
    }
}