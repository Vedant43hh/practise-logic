class Solution {
    public long maxProduct(int[] nums) {
        long max = 0 ; 
        long max2 = 0 ;
        for(int x : nums){
            long v = Math.abs((long) x) ;
            if(v>max){
                max2 = max ; 
                max = v ;
            }else if(v>max2){
                max2 = v ;
            }
        }
        return max*max2*100000L ;
    }
}