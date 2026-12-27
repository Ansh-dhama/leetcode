class Solution {
    Integer[][] memo;
    int MOD = 1_000_000_007;
    public int countRoutes(int[] locations, int start, int finish, int fuel) {

        int n = locations.length;
        memo = new Integer[n][fuel+1];
        return solve(start, locations, finish , fuel);
    }

    private int solve(int index , int[] locations , int finish , int fuel){
        int n = locations.length;
           int count = index == finish ? 1 : 0;
           if(memo[index][fuel] !=null) return memo[index][fuel];
           for(int i =0;i<n;i++){
                if(i == index) continue;
                long cost = Math.abs(locations[index] - locations[i]);
                // if(i == finish ) count++;
                if(cost <= fuel){
                    count = (count +  solve(i , locations, finish , fuel - (int) cost)) %  MOD;
                }
           }

           return memo[index][fuel] = count ;
    }
}