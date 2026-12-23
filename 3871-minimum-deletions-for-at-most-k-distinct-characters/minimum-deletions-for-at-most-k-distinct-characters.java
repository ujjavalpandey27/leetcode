class Solution {
    public int minDeletion(String s, int k) {
    
    int[] arr=new int[26];
        for (int i = 0; i <s.length() ; i++) {
            arr[s.charAt(i)-'a']++;
        }
        Arrays.sort(arr);
        int total=s.length();
     
        for (int i = 0; i <k  ; i++) {
            total-=arr[arr.length-1-i];
        }
        return total;

    }
}