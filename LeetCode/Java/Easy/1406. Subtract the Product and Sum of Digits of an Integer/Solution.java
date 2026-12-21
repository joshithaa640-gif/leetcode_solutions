class Solution {
    public int subtractProductAndSum(int n) {
        int div=1,p=1,s=0;
        while(div<=n)
{
    int d=(n/div)%10;
    p=p*d;
    s=s+d;
    div=div*10;
} 
return p-s;
   }

}