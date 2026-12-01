class Solution {
    public int areaOfMaxDiagonal(int[][] d) {
        int n = d.length ;
        int area = 0 ;
        int diag = 0 ;

        for(int i = 0 ; i < n ; i++){
            int l = d[i][0] ;
            int w = d[i][1] ;
            int curr = l*l+w*w ;

            if(curr > diag || (curr == diag && l*w>area)){
                diag = curr ;
                area = l*w ;
            }
        }
        return area ;
    }
}