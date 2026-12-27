class Solution {
    public int hIndex(int[] citations) {
        
        int left =0;
        int right = citations.length;

        while(left <  right){
            int mid = left + ( right - left + 1)/2;

            if(check(mid , citations)){
                left = mid;
            }else{
                right =  mid -1;
            }
        }
        return left;
    }
    private boolean check(int h  , int[] citations){
        
        int n = citations.length;

        return h == 0 || citations[n - h] >= h;
    }
}