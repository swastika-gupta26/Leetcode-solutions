class Solution {
    public String kthDistinct(String[] arr, int k) {
        int res_k=0;
        for(int i=0; i<= arr.length-1; i++){
            boolean sats= true;
            for(int j=0; j<= arr.length-1; j++){
                if(i == j){
                    continue;
                }
                if(arr[i].equals(arr[j])){
                  sats=false;
                }
            }
            if(sats==true){
              res_k++;
              if(k == res_k){
                return arr[i];
              }
            }
        }
        return "";
    }
}