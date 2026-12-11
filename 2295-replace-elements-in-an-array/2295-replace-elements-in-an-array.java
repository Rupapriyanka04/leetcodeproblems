class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>  hm=new HashMap<>();
        for(int i=0;i<nums.length;i++) 
            hm.put(nums[i],i);
        for(int[] op:operations) {
            int oVal=op[0];
            int nVal=op[1];
            int index=hm.get(oVal);
            nums[index]=nVal;
            hm.remove(oVal);
            hm.put(nVal,index);
        }
        return nums;
    }
}