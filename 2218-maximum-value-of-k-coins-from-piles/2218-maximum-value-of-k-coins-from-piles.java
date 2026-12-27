class Solution {
    Integer[][] memo;
    public int maxValueOfCoins(List<List<Integer>> piles, int k) {
        memo = new Integer[piles.size()][k+1];
        return solve(0 , piles , k);
    }
    private int solve(int index ,List<List<Integer>> piles , int k){
        if(index >= piles.size()) return 0;
        if(k == 0) return 0;
      if(memo[index][k] != null) return memo[index][k];
        int ans = 0;
        int sum  =0;
         List<Integer> curr = piles.get(index);
         for(int i =0;i< Math.min(k, curr.size());i++){
 sum += curr.get(i);
              ans = Math.max(ans , sum + solve(index+1, piles , k-i-1));
         }
         ans = Math.max(ans , solve(index +1 , piles , k));


         return memo[index][k] = ans;

    }

}