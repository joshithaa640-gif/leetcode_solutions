class Solution {
    public int numWaterBottles(int n, int numExchange) {
        int drink=n;
        while(n>=numExchange){
            drink+=(n/numExchange);
            n=(n/numExchange)+(n%numExchange);
        }
        return drink;

        
          }
        
}