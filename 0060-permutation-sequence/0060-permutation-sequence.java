class Solution {
    public String swap(String str,int i,int j){

        StringBuilder sb = new StringBuilder(str);
        char temp = sb.charAt(i);
        sb.setCharAt(i, sb.charAt(j));
        sb.setCharAt(j, temp);
        return sb.toString();

    }
    public void permute(String str,int i, ArrayList<String> arr){
        if(i==str.length()){
            arr.add(str);
            return ;
        }

        for(int j=i; j<str.length(); j++){
            str = swap(str, i, j);
            permute(str,i+1,arr);
            str = swap(str, i, j);
        }

    }
    public String getPermutation(int n, int k) {

        StringBuilder str = new StringBuilder("");

        for(int i=1; i<=n; i++){
            str.append(i);
        }

        ArrayList<String> arr = new ArrayList<>();

        permute(str.toString(), 0, arr);
        Collections.sort(arr);
        return arr.get(k-1);

    }
}