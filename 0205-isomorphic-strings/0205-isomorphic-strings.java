class Solution {
    public boolean isIsomorphic(String s, String t) {

        HashMap<Character, Character> m1 = new HashMap<>();
        HashMap<Character, Character> m2 = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            if(m1.containsKey(s.charAt(i))){
                char ch = m1.get(s.charAt(i));
                if(ch!=t.charAt(i))
                    return false;
            }else
                m1.put(s.charAt(i), t.charAt(i));

            if(m2.containsKey(t.charAt(i))){
                char ch = m2.get(t.charAt(i));
                if(ch!=s.charAt(i))
                    return false;
            }else
                m2.put(t.charAt(i), s.charAt(i));
        }

        return true;
        
    }
}