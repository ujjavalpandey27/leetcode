class Solution {
    public boolean lemonadeChange(int[] bills) {
        int[] change=new int[3];
        for (int i = 0; i < bills.length; i++) {
            if(bills[i]==5){
                change[0]++;

            }
            else if (bills[i]==10) {
                if(change[0]>=1){
                    change[1]++;
                    change[0]--;

                }
                else{
                    return false;
                }

            }
            else{
                if(change[0]>=3|| (change[1]>=1 && change[0]>=1)){
                    change[2]++;
                    if(change[1]>=1 && change[0]>=1){
                        change[1]--;
                        change[0]--;
                    }
                    else 
                        change[0]-=3;
                }
                else
                    return false;
            }


        }
        return true;
    }
}