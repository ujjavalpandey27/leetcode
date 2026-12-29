class Solution {
    int jump(int[] nums) {
        int curend=0;
        int farthest=0;
        int jumps=0;

        for (int i = 0; i <nums.length-1 ; i++) {

        farthest=Math.max(farthest,nums[i]+i);
                if(farthest>=nums.length-1){
                    return jumps+1;
                }
                if(i==curend){
                    jumps++;
                    curend=farthest;
                }
        }  
        
        return jumps;


    }
}