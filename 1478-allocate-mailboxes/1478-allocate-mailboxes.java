class Solution {
    int[][] cost;
    Integer[][] memo;
    int INF = 1000_000_000;
    public int minDistance(int[] houses, int k) {
        Arrays.sort(houses);
        int n = houses.length;
    cost = new int[n][n];
    memo = new Integer[n][k+1];
 
        int[] prefix = new int[n+1];

        for(int i =0;i<n;i++){
            prefix[i+1] = prefix[i] + houses[i];
        }

        
        for(int i =0;i<n;i++){
            for(int j =i;j<n;j++){
                 int mid = (i + j) /2;
                int leftCost = houses[mid] * (mid- i) - (prefix[mid] - prefix[i]);
                int rightCost = (prefix[j+1] - prefix[mid+1]) - houses[mid] * (j- mid);
                cost[i][j] = leftCost + rightCost;
            }
        }

        return solve(0,k);
    }
    private int solve(int i , int k){
        if(i >= cost.length) return k == 0 ? 0 : INF;

        if(k == 0) return INF;
if(memo[i][k] != null) return memo[i][k];

        int currCost = INF;

        for(int end= i ;end<cost.length;end++){
            int curr = cost[i][end];

            int remain = solve(end+1 , k-1);

            currCost = Math.min(currCost , curr+ remain);
            
        }

        return memo[i][k] = currCost;
    }
}