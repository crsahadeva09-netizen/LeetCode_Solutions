class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            if(i%2==0){
                char ch = s.charAt(i);
                sb.append(ch);
                if(i+1<s.length())
                    sb.append((char)(ch+Integer.parseInt(s.charAt(i+1)+"")));
            }
        }

        return sb.toString();
    }
}