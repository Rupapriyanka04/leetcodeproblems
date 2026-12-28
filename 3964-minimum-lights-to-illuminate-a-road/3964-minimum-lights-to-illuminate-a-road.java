class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] diff=new int[n+1];

        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int l=Math.max(0,i-lights[i]);
                int r=Math.min(n-1,i+lights[i]);
                diff[l]++;
                diff[r+1]--;
            }
        }

        int cover=0,count=0,len=0;

        for(int i=0;i<n;i++){
            cover+=diff[i];

            if(cover==0){
                len++;
            }
            else{
                count+=(len+2)/3;
                len=0;
            }
        }

        count+=(len+2)/3;
        return count;
    }
}