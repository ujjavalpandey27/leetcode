class Solution {
    public int candy(int[] ratings) {
        int[] arr=new int[ratings.length];
        for(int i=0;i<ratings.length;i++){
        arr[i]++;
        }
        for(int i=1;i<ratings.length;i++){
            if(ratings[i]>ratings[i-1]){
                arr[i]=arr[i - 1] + 1;

            }
        }

        for(int i=ratings.length-2;i>=0;i--){
            if(ratings[i+1]<ratings[i]){
                arr[i]=Math.max(arr[i+1]+1,arr[i]);

            }
        }

        int count=0;
        for (int i = 0; i < ratings.length; i++) {
            count+=arr[i];
        }
        return count;

    }
}