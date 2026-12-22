class Solution {
    public int minDeletion(String s, int k) {
         HashMap<Character,Integer> hm=new HashMap<>();
         for(int i=0;i<s.length();i++) {
            char ch=s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
         }
         if(hm.size()<=k)
            return 0;
         ArrayList<Integer> a=new ArrayList<>(hm.values());
         Collections.sort(a);
         int d=0;
         int r=hm.size()-k;
         for(int i=0;i<r;i++)
             d+=a.get(i);
         return d;
    }
}