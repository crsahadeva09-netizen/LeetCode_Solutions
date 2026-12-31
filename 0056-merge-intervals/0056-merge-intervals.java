class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a,b)->Integer.compare(a[0], b[0]));

        ArrayList<int[]> li = new ArrayList<>();
        int n = intervals.length, i=0;

        for(i=0; i<n-1; i++){
                
            int a = intervals[i][0];
            int b = intervals[i][1];
            while(i<n-1 && b >= intervals[i+1][0]){
                b = Math.max(b, intervals[i+1][1]);
                i++;
            }
            li.add(new int[]{a,b});
        }

        if(i==n-1){
            li.add(new int[]{intervals[i][0], intervals[i][1]});
        }

        return li.toArray(new int[li.size()][]);        
    }
}