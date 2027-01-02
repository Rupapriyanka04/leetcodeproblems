class Solution {
    public int secondHighest(String s) {
        int max=-1,sec=-1;
        for(char ch:s.toCharArray()) {
            if(ch>='0' && ch<='9') {
                int n=ch-'0';
                if(n>max) {
                    sec=max;
                    max=n;
                }
                else if(n<max && n>sec) 
                   sec=n;
            }
        }
        return sec;
    }
}