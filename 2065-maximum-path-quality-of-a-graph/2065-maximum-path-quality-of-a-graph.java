class Solution {
    int ans = 0;
    public int maximalPathQuality(int[] values, int[][] edges, int maxTime) {
        List<List<int[]>> list = new ArrayList<>();

        for(int i =0;i<values.length;i++){
            list.add(new ArrayList<>());
        }
        for(int[] edge : edges){
             int from = edge[0];
             int to = edge[1];
             list.get(from).add(new int[]{to , edge[2]});
             list.get(to).add(new int[]{from , edge[2]});
        }
    //     Queue<Pair> queue = new ArrayDeque<>();
    //     Set<Integer> startPath = new HashSet<>();
    //     startPath.add(0);
    //     queue.offer(new Pair(0,0,values[0] ,startPath));

    //     int ans = 0;
    //     while(!queue.isEmpty()){
    //         Pair  pair = queue.poll();
    //         int node = pair.node;
    //         int value = pair.value;
    //         int time = pair.time;
    //         Set<Integer> path = pair.path;
            
    //         if(node == 0){
    //             ans = Math.max(ans , value);
    //         }
    //         if(time > maxTime) continue;

    //         for(int[] next : list.get(node)){
    //              int curr= next[0];
    //              int nextT = next[1] + time;
    //              int nextValue= value;
    //              if(nextT > maxTime) continue;
    //              Set<Integer> nextPath = new HashSet<>(path);
    //              if(!path.contains(curr)){
    //                 nextValue += values[curr];
    //                 nextPath.add(curr);
    //              }
    //              queue.offer(new Pair(curr , nextT , nextValue , nextPath));
    //         }

    //     }
    
    //    return ans;
    // }
    // class Pair{
    //     int node;
    //     int time;
    //     int value;
    //     Set<Integer> path;

    //     Pair(int node , int time ,int value, Set<Integer> path){
    //         this.node = node;
    //         this.time = time;
    //         this.value = value;
    //         this.path = new HashSet<>(path);
    //     }

         boolean[] visited = new boolean[values.length];
        visited[0] = true;

         dfs(0 , 0 , values[0] ,maxTime , values ,list , visited);

         return ans;
    }
    private void dfs(int node , int time , int quality , int  maxTime ,int[] values, List<List<int[]>> list , boolean[] visited){
        if(node == 0){
            ans =Math.max(ans , quality);
        }

        for(int[] next : list.get(node)){
             
             int curr = next[0];
             int nextTime = next[1];
             nextTime += time;
             if(nextTime > maxTime) continue;

             boolean isNew = !visited[curr];
visited[curr] = true;
             int nextQuality = quality;

        if (isNew) {
            nextQuality += values[curr];
        }

dfs(curr, nextTime, nextQuality, maxTime, values, list, visited);
             if(isNew){
                visited[curr] = false;
             }
        }

    }
}