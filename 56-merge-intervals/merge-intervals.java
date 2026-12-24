class Solution {
    public int[][] merge(int[][] interval) {
        List<List<Integer>> intervals = new ArrayList<>();
        for (int[] row : interval) {
            intervals.add(Arrays.asList(row[0], row[1]));
        }
        intervals.sort((a, b) -> Integer.compare(a.get(0), b.get(0)));

        int i=0;
        while(i<intervals.size()-1){
            if(intervals.get(i).get(1)>=intervals.get(i+1).get(0)){
                int start=Math.min(intervals.get(i).get(0),intervals.get(i+1).get(0));

                int end=Math.max(intervals.get(i).get(1),intervals.get(i+1).get(1));


                intervals.remove(i+1);
                intervals.remove(i);
                intervals.add(i,Arrays.asList(start, end));



            }
            else{
                i++;
            }
            
        }
        
        int[][] ans = new int[intervals.size()][2];
        for (int j = 0; j < intervals.size(); j++) {
            ans[j][0] = intervals.get(j).get(0);
            ans[j][1] = intervals.get(j).get(1);
        }
        return ans;

    }
}