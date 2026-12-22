class Solution {
    public int[] getOrder(int[][] tasks) {
        boolean flag=true;
        int[][] arr=new int[tasks.length][3];
        for (int i = 0; i < tasks.length; i++) {
            arr[i][0]=i;
            arr[i][1]=tasks[i][0];
            arr[i][2]=tasks[i][1];
            
        }

        Arrays.sort(arr,(a,b)->a[1]-b[1]);

        PriorityQueue<int[]> que=new PriorityQueue<>((a,b)->{
            if(Integer.compare(a[2],b[2])==0){
                return Integer.compare(a[0],b[0]); 
            }
            else return Integer.compare(a[2],b[2]);
        });

        long time =0;
        int[] ans=new int[tasks.length];
        int idx=0;
        for(int i=0;i< tasks.length;i++){
            
            
            if(que.isEmpty() && time < arr[idx][1]){
                time = arr[idx][1];
            }
            while(idx<tasks.length && arr[idx][1]<=time){
                que.add(arr[idx]);
                idx++;
            }
            
            int[] a=que.poll();
            time+=a[2];
            ans[i]=a[0];



        }
    return ans;



    }
}