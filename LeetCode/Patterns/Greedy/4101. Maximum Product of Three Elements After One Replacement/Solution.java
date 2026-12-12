class Solution {
    public long maxProduct(int[] nums) {
        long max1=0;
        long max2=0;
        for(int num:nums){
            long n=Math.abs((long)num);
            if(n>max1){
                max2=max1;
                max1=n;
            }
            else if(n>max2){
                max2=n;
            }
        }
        return max1*max2*100000;
    }
}