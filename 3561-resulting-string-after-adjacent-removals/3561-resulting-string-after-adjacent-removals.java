class Solution {
    public String resultingString(String s) {

        StringBuilder sb = new StringBuilder(s);
        int i=1, n=s.length();

        while(i<n){

            if(i==0)
                i++;
            
            int f = sb.charAt(i-1);
            int l = sb.charAt(i);

            int diff = Math.abs(f-l);
            boolean consecutive = (diff==1 || diff==25);

            if(consecutive){
                sb = sb.delete(i-1, i+1);
                n-=2;
                i = Math.max(1, i-1);
            }else
                i++;
        }

        return sb.toString();
        
    }
}