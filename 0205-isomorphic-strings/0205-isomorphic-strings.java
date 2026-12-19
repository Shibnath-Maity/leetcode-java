class Solution {
    public boolean isIsomorphic(String s, String t) {

        HashMap<Character,Character>C1=new HashMap<>();
        HashMap<Character,Character>C2=new HashMap<>();
        for(int i=0;i<s.length();i++){

            char a= s.charAt(i);
            char b=t.charAt(i);
            if(C1.containsKey(a) && C1.get(a)!=b){
                return false;
            }
         if(C2.containsKey(b) && C2.get(b)!=a){
                return false;
            }
            C1.put(a,b);
            C2.put(b,a);
        

        
    }
    return true;
}
}