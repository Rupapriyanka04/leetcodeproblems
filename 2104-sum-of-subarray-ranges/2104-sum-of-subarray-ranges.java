class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++) {
            int min=nums[i];
            int max=nums[i];
            for(int r=i;r<nums.length;r++) {
                min=Math.min(min,nums[r]);
                max=Math.max(max,nums[r]);
                sum+=(long)max-min;
            }
        }
        return sum;
    }
}