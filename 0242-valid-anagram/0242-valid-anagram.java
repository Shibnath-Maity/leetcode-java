class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }
      HashMap<Character,Integer>Map1=new HashMap<>();
            HashMap<Character,Integer>Map2=new HashMap<>();

            for(int i=0;i<s.length();i++){
                char a=s.charAt(i);
                char b=t.charAt(i);

                Map1.put(a,Map1.getOrDefault(a,0)+1);
                
                Map2.put(b,Map2.getOrDefault(b,0)+1);
                
            }
            return Map1.equals(Map2);
        
    }
}