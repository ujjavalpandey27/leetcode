class Solution {
    public int[][] merge(int[][] intervals) {
    Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
    ArrayList<int[]> arr= new ArrayList<>();
    arr.add(intervals[0]);
        for (int i = 1; i <intervals.length ; i++) {
            if(arr.getLast()[1]>=intervals[i][0]){
                int start= Math.min(arr.getLast()[0],intervals[i][0]);
                int end= Math.max(arr.getLast()[1],intervals[i][1]);
                arr.removeLast();
                arr.addLast(new int[] {start,end});
            }
            else{
                arr.add(intervals[i]);
            }

        }

        return arr.toArray(new int[0][]);
    }
}