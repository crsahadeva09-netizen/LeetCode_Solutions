class Solution {
    public boolean isPrefixString(String s, String[] words) {

        int n = s.length(), cnt=0;

        for(int i=0; i<words.length; i++){
            String str = words[i];
            for(int j=0; j<str.length(); j++){
                if(cnt==n || str.charAt(j)!=s.charAt(cnt))
                    return false;
                cnt++;
            }
            if(cnt==n)
                return true;
        }


        return false;
        
    }
}