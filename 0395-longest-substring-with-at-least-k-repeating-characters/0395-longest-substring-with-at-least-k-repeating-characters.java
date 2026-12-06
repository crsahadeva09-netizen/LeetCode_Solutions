class Solution {
    public int longestSubstring(String s, int k) {
        int res = 0;
        int n = s.length();

        for(int i=0; i<n; i++){
            int[] arr = new int[26];

            for(int j=i; j<s.length(); j++){
                boolean p = true;
                char c = s.charAt(j);
                if(arr[c-'a']<k){
                    arr[c-'a']++;
                }
                for(int z=0; z<26; z++){
                    if(arr[z]<k && arr[z]!=0){
                        p = false;
                        break;
                    }
                }
                if(p){
                    res = Math.max(res, j+1-i);
                }
            }
        }
        

        return res;
    }
}