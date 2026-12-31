class Solution {
    public int findCenter(int[][] edges) {
         int prev1 = edges[0][0];
         int prev2= edges[0][1];
        for(int i=1; i<edges.length; i++){
           if(prev1 == edges[i][0]){
            return prev1;
           }
           else if(prev1 == edges[i][1]){
            return prev1;
           }
            else if(prev2 == edges[i][0]){
            return prev2;
           }
           else{
            return prev2;
           }
        }
        return -1;
    }
}