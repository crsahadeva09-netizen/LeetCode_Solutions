class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {

        ArrayList<String> ans = new ArrayList<>();

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        for(int i=0; i<26; i++){
            arr.add(new ArrayList<>());
        }

        for(int i=0; i<pattern.length(); i++){
            arr.get(pattern.charAt(i)-'a').add(i);
        }

        for(int i=0; i<words.length; i++){
            String str = words[i];

            boolean fit = true;

            ArrayList<ArrayList<Integer>> arr1 = new ArrayList<>();
            boolean[] Visited = new boolean[26];

            for(int j=0; j<26; j++){
                arr1.add(new ArrayList<>());
            }

            for(int j=0; j<str.length(); j++){
                arr1.get(str.charAt(j)-'a').add(j);
            }

            for(int j=0; j<26; j++){

                if(arr.get(j).isEmpty())
                    continue;
                
                boolean found = false;

                for(int k=0; k<26; k++){

                    if(!Visited[k] && arr.get(j).equals(arr1.get(k))){
                        Visited[k] = true;
                        found = true;
                        break;
                    }

                }

                if(!found){
                    fit = false;
                    break;
                }
            }

            if(fit)
                ans.add(str);
        }

        return ans;
        
    }
}