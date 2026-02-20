//441
class Solution {
    public int arrangeCoins(int n) {
      long first = 1;
      long end= n;
      while(first <= end){
        long mid = first+(end - first)/2;
        long coins = mid * (mid + 1) / 2;
        if(coins==n){
            return(int) mid;
        }else if(coins<n){
            first = mid+1;
        }else{
            end = mid-1;
        }
      }
      return(int) end;  
    }
}
