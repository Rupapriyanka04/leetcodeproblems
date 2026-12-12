class Solution {
    public long maxProduct(int[] nums) {
        long f=Long.MIN_VALUE;
        long s=Long.MIN_VALUE;
        long f1=Long.MAX_VALUE;
        long s1=Long.MAX_VALUE;
        for(int i=0;i<nums.length;i++) {
            if(nums[i]>f) {
                s=f;
                f=nums[i];
            }
            else if(nums[i]>s)
                s=nums[i];
            if(nums[i]<f1) {
                s1=f1;
                f1=nums[i];
            }
            else if(nums[i]<s1)
                s1=nums[i];
        }
        long a=f*s*100000L;
        long b=f1*s1*100000L;
        long c=f*f1*-100000L;
        long d=f*f1*100000L;
        return  Math.max(Math.max(a,b),Math.max(c,d)); 
    }
}